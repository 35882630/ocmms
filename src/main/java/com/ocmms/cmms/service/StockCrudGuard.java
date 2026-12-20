package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class StockCrudGuard {

    private final EntityManager em;
    private final JdbcTemplate jdbc;

    public StockCrudGuard(EntityManager em, JdbcTemplate jdbc) {
        this.em = em;
        this.jdbc = jdbc;
    }

    private static boolean same(BigDecimal a, BigDecimal b) {
        return a == null ? b == null : b != null && a.compareTo(b) == 0;
    }

    private static void reject(String message) {
        throw new ResponseStatusException(HttpStatus.CONFLICT, message);
    }

    private static void validate(BigDecimal value) {
        if (value == null) return;
        try {
            BigDecimal scaled = value.setScale(2, RoundingMode.UNNECESSARY);
            if (scaled.signum() < 0 || scaled.precision() > 21) reject("Invalid quantity");
        } catch (ArithmeticException ex) {
            reject("Quantity must have at most two decimal places");
        }
    }

    public MaterialInventory lockMaterial(Long id) {
        MaterialInventory entity = em.find(MaterialInventory.class, id, LockModeType.PESSIMISTIC_WRITE);
        if (entity == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return entity;
    }

    public ProcurementInformation lockProcurement(Long id) {
        ProcurementInformation entity = em.find(ProcurementInformation.class, id, LockModeType.PESSIMISTIC_WRITE);
        if (entity == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return entity;
    }

    public void createMaterial(MaterialInventoryDTO dto) {
        validate(dto.getAvailableStock());
        if (dto.getAvailableStock() != null && dto.getAvailableStock().signum() != 0) reject(
            "New stock must be received through stock documents"
        );
        if (dto.getAvailableStock() == null) dto.setAvailableStock(BigDecimal.ZERO);
    }

    public void updateMaterial(MaterialInventoryDTO dto, boolean partial) {
        MaterialInventory current = lockMaterial(dto.getId());
        validate(dto.getAvailableStock());
        if (dto.getAvailableStock() != null && !same(dto.getAvailableStock(), current.getAvailableStock())) reject(
            "Stock can only be changed through stock documents"
        );
        if (!partial && dto.getAvailableStock() == null) dto.setAvailableStock(current.getAvailableStock());
    }

    public void createProcurement(ProcurementInformationDTO dto) {
        validate(dto.getInstocked());
        validate(dto.getQuantity());
        if (dto.getInstocked() != null && dto.getInstocked().signum() != 0) reject("Received quantity is managed by stock receipts");
        if (dto.getInstocked() == null) dto.setInstocked(BigDecimal.ZERO);
    }

    public void updateProcurement(ProcurementInformationDTO dto, boolean partial) {
        ProcurementInformation current = lockProcurement(dto.getId());
        validate(dto.getQuantity());
        validate(dto.getInstocked());
        if (dto.getInstocked() != null && !same(dto.getInstocked(), current.getInstocked())) reject(
            "Received quantity is managed by stock receipts"
        );
        if (!partial && dto.getInstocked() == null) dto.setInstocked(current.getInstocked());
        BigDecimal quantity = partial && dto.getQuantity() == null ? current.getQuantity() : dto.getQuantity();
        if (!same(quantity, current.getQuantity())) {
            if (current.getInstocked() == null || quantity == null || quantity.compareTo(current.getInstocked()) < 0) reject(
                "Procurement quantity cannot be changed below or without known received quantity"
            );
        }
        if (!partial || dto.getMaterialInventory() != null) {
            Long previous = current.getMaterialInventory() == null ? null : current.getMaterialInventory().getId();
            Long next = dto.getMaterialInventory() == null ? null : dto.getMaterialInventory().getId();
            if (
                !Objects.equals(previous, next) &&
                (current.getInstocked() == null ||
                    current.getInstocked().signum() != 0 ||
                    !jdbc
                        .query(
                            "select id from material_stock_line where procurement_id=? limit 1 for update",
                            (rs, row) -> rs.getLong(1),
                            dto.getId()
                        )
                        .isEmpty())
            ) reject("Cannot change material on a referenced procurement");
        }
    }
}
