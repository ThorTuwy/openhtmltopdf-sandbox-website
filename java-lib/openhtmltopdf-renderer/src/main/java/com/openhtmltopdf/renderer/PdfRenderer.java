package com.openhtmltopdf.renderer;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.stream.Collectors;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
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
    * @return diagnostic messages
    */
    public static String renderPdf(String html, String outputPath) {
        return renderPdf(html, outputPath, null);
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

        String resolvedBaseUri = baseUri == null ? "" : baseUri;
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
}
