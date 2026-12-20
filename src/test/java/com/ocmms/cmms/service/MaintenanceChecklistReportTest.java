package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Test;

class MaintenanceChecklistReportTest {

    @Test
    void rendersPrintablePdfWithChineseLabels() throws Exception {
        byte[] pdf = new MaintenanceChecklistReport().blank("TEST-123");
        assertThat(new String(pdf, 0, 5, StandardCharsets.US_ASCII)).isEqualTo("%PDF-");
        assertThat(pdf.length).isGreaterThan(1000);
        try (var document = Loader.loadPDF(pdf)) {
            assertThat(document.getNumberOfPages()).isEqualTo(1);
            assertThat(new PDFTextStripper().getText(document)).contains("TEST-123", "操作前状态", "检查人", "恢复");
        }
    }
}
