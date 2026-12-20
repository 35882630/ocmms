package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.service.MaterialStockService.Document;
import com.ocmms.cmms.service.MaterialStockService.Line;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.server.ResponseStatusException;

class MaterialStockServiceTest {

    private final MaterialStockService service = new MaterialStockService(mock(JdbcTemplate.class), mock(EntityManager.class));

    @Test
    void rejectsDuplicateMaterialAndLocation() {
        Line line = new Line(1L, 2L, BigDecimal.ONE, null, null, null);
        assertThatThrownBy(() -> service.saveDocument(null, new Document(null, "ISSUE", null, List.of(line, line)))).isInstanceOf(
            ResponseStatusException.class
        );
    }

    @Test
    void rejectsInvalidScaleAndZeroIssue() {
        Line rounding = new Line(1L, 2L, new BigDecimal("0.001"), null, null, null);
        Line zero = new Line(1L, 2L, BigDecimal.ZERO, null, null, null);
        assertThatThrownBy(() -> service.saveDocument(null, new Document(null, "RECEIPT", null, List.of(rounding)))).isInstanceOf(
            ResponseStatusException.class
        );
        assertThatThrownBy(() -> service.saveDocument(null, new Document(null, "ISSUE", null, List.of(zero)))).isInstanceOf(
            ResponseStatusException.class
        );
    }

    @Test
    void rejectsProcurementOnIssue() {
        Line line = new Line(1L, 2L, BigDecimal.ONE, 3L, null, null);
        assertThatThrownBy(() -> service.saveDocument(null, new Document(null, "ISSUE", null, List.of(line)))).isInstanceOf(
            ResponseStatusException.class
        );
    }
}
