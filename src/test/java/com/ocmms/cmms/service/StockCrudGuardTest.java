package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.server.ResponseStatusException;

class StockCrudGuardTest {

    EntityManager em = mock(EntityManager.class);
    StockCrudGuard guard = new StockCrudGuard(em, mock(JdbcTemplate.class));

    @Test
    void cannotCreateOrOverwriteStockAndUnknownIsNotZero() {
        MaterialInventoryDTO dto = new MaterialInventoryDTO();
        dto.setAvailableStock(new BigDecimal("1"));
        assertThatThrownBy(() -> guard.createMaterial(dto)).isInstanceOf(ResponseStatusException.class);
        dto.setId(1L);
        when(em.find(MaterialInventory.class, 1L, LockModeType.PESSIMISTIC_WRITE)).thenReturn(new MaterialInventory().availableStock(null));
        dto.setAvailableStock(BigDecimal.ZERO);
        assertThatThrownBy(() -> guard.updateMaterial(dto, false)).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void procurementCannotForgeReceiptsOrReduceBelowReceived() {
        ProcurementInformationDTO dto = new ProcurementInformationDTO();
        dto.setInstocked(new BigDecimal("1"));
        assertThatThrownBy(() -> guard.createProcurement(dto)).isInstanceOf(ResponseStatusException.class);
        dto.setId(1L);
        when(em.find(ProcurementInformation.class, 1L, LockModeType.PESSIMISTIC_WRITE)).thenReturn(
            new ProcurementInformation().quantity(new BigDecimal("5")).instocked(new BigDecimal("4"))
        );
        dto.setInstocked(new BigDecimal("4"));
        dto.setQuantity(new BigDecimal("3"));
        assertThatThrownBy(() -> guard.updateProcurement(dto, false)).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void quantitiesCannotRoundOrOverflow() {
        ProcurementInformationDTO dto = new ProcurementInformationDTO();
        dto.setQuantity(new BigDecimal("0.001"));
        assertThatThrownBy(() -> guard.createProcurement(dto)).isInstanceOf(ResponseStatusException.class);
        dto.setQuantity(new BigDecimal("10000000000000000000.00"));
        assertThatThrownBy(() -> guard.createProcurement(dto)).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void omittedSystemFieldsDefaultOnlyForNewRecordsAndSurviveFullUpdates() {
        MaterialInventoryDTO freshMaterial = new MaterialInventoryDTO();
        guard.createMaterial(freshMaterial);
        assertThat(freshMaterial.getAvailableStock()).isEqualByComparingTo("0");
        ProcurementInformationDTO freshProcurement = new ProcurementInformationDTO();
        guard.createProcurement(freshProcurement);
        assertThat(freshProcurement.getInstocked()).isEqualByComparingTo("0");

        MaterialInventoryDTO material = new MaterialInventoryDTO();
        material.setId(11L);
        when(em.find(MaterialInventory.class, 11L, LockModeType.PESSIMISTIC_WRITE)).thenReturn(
            new MaterialInventory().availableStock(new BigDecimal("7.50"))
        );
        guard.updateMaterial(material, false);
        assertThat(material.getAvailableStock()).isEqualByComparingTo("7.50");

        ProcurementInformationDTO procurement = new ProcurementInformationDTO();
        procurement.setId(12L);
        procurement.setQuantity(new BigDecimal("10"));
        when(em.find(ProcurementInformation.class, 12L, LockModeType.PESSIMISTIC_WRITE)).thenReturn(
            new ProcurementInformation().quantity(new BigDecimal("10")).instocked(new BigDecimal("3"))
        );
        guard.updateProcurement(procurement, false);
        assertThat(procurement.getInstocked()).isEqualByComparingTo("3");
        procurement.setInstocked(new BigDecimal("2"));
        assertThatThrownBy(() -> guard.updateProcurement(procurement, false)).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void historicalUnknownRemainsUnknownOnFullUpdate() {
        MaterialInventoryDTO material = new MaterialInventoryDTO();
        material.setId(11L);
        when(em.find(MaterialInventory.class, 11L, LockModeType.PESSIMISTIC_WRITE)).thenReturn(
            new MaterialInventory().availableStock(null)
        );
        guard.updateMaterial(material, false);
        assertThat(material.getAvailableStock()).isNull();
        ProcurementInformationDTO procurement = new ProcurementInformationDTO();
        procurement.setId(12L);
        procurement.setQuantity(new BigDecimal("10"));
        when(em.find(ProcurementInformation.class, 12L, LockModeType.PESSIMISTIC_WRITE)).thenReturn(
            new ProcurementInformation().quantity(new BigDecimal("10")).instocked(null)
        );
        guard.updateProcurement(procurement, false);
        assertThat(procurement.getInstocked()).isNull();
    }
}
