package com.openhtmltopdf.renderer;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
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
    private static final String DEFAULT_BASE_URI = "classpath:/";

    private PdfRenderer() {
    }

    /**
    * Renders the supplied HTML to a PDF file.
    *
    * @param html       the HTML document to render
    * @param outputPath destination path
    * @return diagnostic messages
    */
    public static String renderPdf(String html, String outputPath) {
        return renderPdf(html, outputPath, DEFAULT_BASE_URI);
    }

    /**
    * Renders the supplied HTML to a PDF file.
    *
    * @param html       the HTML document to render
    * @param outputPath destination path
    * @param baseUri    base URI used to resolve relative resources, or {@code null}
    * @return diagnostic messages
    */
    public static String renderPdf(String html, String outputPath, String baseUri) {
        if (html == null || html.trim().isEmpty()) {
            return "FATAL: No content provided!";
        }
        if (outputPath == null || outputPath.trim().isEmpty()) {
            return "FATAL: No output path provided!";
        }

        String resolvedBaseUri = baseUri == null ? DEFAULT_BASE_URI : baseUri;
        File outputFile = new File(outputPath);
        List<Diagnostic> diagnostics = new ArrayList<>();

        try {
            File parent = outputFile.getParentFile();
            if (parent != null) {
                parent.mkdirs();
            }

            org.w3c.dom.Document document = W3CDom.convert(Jsoup.parse(html, resolvedBaseUri));

            try (OutputStream output = Files.newOutputStream(outputFile.toPath())) {
                PdfRendererBuilder builder = new PdfRendererBuilder();

                builder.withW3cDocument(document, resolvedBaseUri);

                builder.useFont(() -> font("SourceSansPro-Regular.ttf"), "Source Sans Pro", 400, FontStyle.NORMAL, true);
                builder.useFont(() -> font("Karla-Bold.ttf"), "Karla", 700, FontStyle.NORMAL, true);
                builder.useFont(() -> font("NotoNaskhArabic-Regular.ttf"), "Noto Naskh Arabic", 400, FontStyle.NORMAL, true);
                builder.useFont(() -> font("NotoSansJP-Regular.ttf"), "Noto Sans JP", 400, FontStyle.NORMAL, true);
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

    private static InputStream font(String name) {
        return PdfRenderer.class.getResourceAsStream("/fonts/" + name);
    }
}
