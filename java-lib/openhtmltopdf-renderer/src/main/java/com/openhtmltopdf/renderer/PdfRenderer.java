package com.openhtmltopdf.renderer;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.openhtmltopdf.bidi.support.ICUBidiReorderer;
import com.openhtmltopdf.bidi.support.ICUBidiSplitter;
import com.openhtmltopdf.objects.zxing.ZXingObjectDrawer;
import com.openhtmltopdf.outputdevice.helper.BaseRendererBuilder.FontStyle;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import com.openhtmltopdf.render.DefaultObjectDrawerFactory;
import com.openhtmltopdf.svgsupport.BatikSVGDrawer;
import com.openhtmltopdf.util.Diagnostic;

import org.jsoup.Jsoup;
import org.jsoup.helper.W3CDom;

public final class PdfRenderer {
    private PdfRenderer() {
    }

    /**
    * Renders the supplied HTML to a PDF file.
    *
    * @param html       the HTML document to render
    * @param outputPath destination path
    * @param baseUri    base URI used to resolve relative resources
    * @return diagnostic messages
    */
    public static String renderPdf(String html, String outputPath, String baseUri) {
        if (html == null || html.trim().isEmpty()) {
            return "FATAL: No content provided!";
        }
        if (outputPath == null || outputPath.trim().isEmpty()) {
            return "FATAL: No output path provided!";
        }
        if (baseUri == null || baseUri.trim().isEmpty()) {
            return "FATAL: No base URI provided!";
        }

        File outputFile = new File(outputPath);
        List<Diagnostic> diagnostics = new ArrayList<>();

        try {
            File parent = outputFile.getParentFile();
            if (parent != null) {
                parent.mkdirs();
            }

            org.w3c.dom.Document document = W3CDom.convert(Jsoup.parse(html, baseUri));

            try (OutputStream output = Files.newOutputStream(outputFile.toPath())) {
                PdfRendererBuilder builder = new PdfRendererBuilder();

                builder.withW3cDocument(document, baseUri);

                builder.useFont(() -> font(baseUri, "SourceSansPro-Regular.ttf"), "Source Sans Pro", 400, FontStyle.NORMAL, true);
                builder.useFont(() -> font(baseUri, "Karla-Bold.ttf"), "Karla", 700, FontStyle.NORMAL, true);
                builder.useFont(() -> font(baseUri, "NotoNaskhArabic-Regular.ttf"), "Noto Naskh Arabic", 400, FontStyle.NORMAL, true);
                builder.useFont(() -> font(baseUri, "NotoSansJP-Regular.ttf"), "Noto Sans JP", 400, FontStyle.NORMAL, true);
                builder.useFontKerning(true);

                builder.useSVGDrawer(new BatikSVGDrawer());
                builder.useUnicodeBidiSplitter(new ICUBidiSplitter.ICUBidiSplitterFactory());
                builder.useUnicodeBidiReorderer(new ICUBidiReorderer());

                DefaultObjectDrawerFactory objects = new DefaultObjectDrawerFactory();
                objects.registerDrawer("image/barcode", new ZXingObjectDrawer());
                builder.useObjectDrawerFactory(objects);

                builder.toStream(output);
                builder.withDiagnosticConsumer(diagnostics::add);
                builder.run();
            }
        } catch (Exception | LinkageError e) {
            return "FATAL: " + e;
        }

        return diagnostics.stream()
            .map(Diagnostic::getFormattedMessage)
            .collect(Collectors.joining("\r\n"));
    }

    private static InputStream font(String baseUri, String name) {
        String path = "fonts/" + name;

        try {
            return new URL(new URL(baseUri), path).openStream();
        } catch (IOException e) {
            throw new RuntimeException("Unable to load font " + name, e);
        }
    }
}
