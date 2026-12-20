package com.ocmms.cmms.service;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.security.SecurityUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class MaterialStockService {

    public record Location(Long id, String code, String description, Long warehouseId) {}

    public record Balance(Long materialId, Long locationId, @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal quantity) {}

    public record Line(
        Long materialId,
        Long locationId,
        @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal quantity,
        Long procurementId,
        @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal snapshotQuantity,
        Long snapshotRevision,
        @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal postedDelta
    ) {
        public Line(
            Long materialId,
            Long locationId,
            BigDecimal quantity,
            Long procurementId,
            BigDecimal snapshotQuantity,
            Long snapshotRevision
        ) {
            this(materialId, locationId, quantity, procurementId, snapshotQuantity, snapshotRevision, null);
        }
    }

    public record Document(Long id, String kind, String status, List<Line> lines, Long originalDocumentId) {
        public Document(Long id, String kind, String status, List<Line> lines) {
            this(id, kind, status, lines, null);
        }
    }

    public record ReconciliationRequest(@JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal quantity) {}

    public record Reconciliation(
        Long id,
        String entityType,
        Long entityId,
        @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal quantity,
        String reconciledBy,
        Instant reconciledAt
    ) {}

    private record StoredLine(
        Long id,
        Long materialId,
        Long locationId,
        BigDecimal quantity,
        Long procurementId,
        BigDecimal snapshotQuantity,
        Long snapshotRevision,
        BigDecimal postedDelta
    ) {}

    private record Stock(BigDecimal quantity, long revision) {}

    private final JdbcTemplate jdbc;
    private final EntityManager em;
    private static final BigDecimal ZERO = BigDecimal.ZERO;

    public MaterialStockService(JdbcTemplate jdbc, EntityManager em) {
        this.jdbc = jdbc;
        this.em = em;
    }

    private static ResponseStatusException bad(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }

    private static ResponseStatusException conflict(String message) {
        return new ResponseStatusException(HttpStatus.CONFLICT, message);
    }

    private static BigDecimal amount(BigDecimal value) {
        if (value == null) throw bad("Quantity is required");
        try {
            BigDecimal result = value.setScale(2, RoundingMode.UNNECESSARY);
            if (result.precision() > 21) throw bad("Quantity exceeds database precision");
            return result;
        } catch (ArithmeticException ex) {
            throw bad("Quantity must have at most two decimal places");
        }
    }

    private long insert(String sql, Object... args) {
        KeyHolder key = new GeneratedKeyHolder();
        jdbc.update(connection -> {
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            for (int i = 0; i < args.length; i++) statement.setObject(i + 1, args[i]);
            return statement;
        }, key);
        return key.getKey().longValue();
    }

    @Transactional(readOnly = true)
    public List<Location> locations() {
        return jdbc.query("select id,code,description,warehouse_id from stock_location order by id", (rs, row) ->
            new Location(rs.getLong(1), rs.getString(2), rs.getString(3), rs.getLong(4))
        );
    }

    public Location saveLocation(Long id, Location location) {
        if (location == null || location.code() == null || location.code().isBlank() || location.warehouseId() == null) throw bad(
            "Location code and warehouse are required"
        );
        if (jdbc.queryForObject("select count(*) from warehouse where id=?", Long.class, location.warehouseId()) == 0) throw bad(
            "Warehouse not found"
        );
        try {
            if (id == null) {
                id = insert(
                    "insert into stock_location (code,description,warehouse_id) values (?,?,?)",
                    location.code(),
                    location.description(),
                    location.warehouseId()
                );
            } else {
                List<Long> warehouses = jdbc.query(
                    "select warehouse_id from stock_location where id=? for update",
                    (rs, row) -> rs.getLong(1),
                    id
                );
                if (warehouses.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                if (
                    !warehouses.get(0).equals(location.warehouseId()) &&
                    (referenced("material_stock_balance", "location_id", id) ||
                        referenced("material_stock_line", "location_id", id) ||
                        referenced("material_stock_count_snapshot", "location_id", id))
                ) throw conflict("A referenced location cannot be moved to another warehouse");
                jdbc.update(
                    "update stock_location set code=?,description=?,warehouse_id=? where id=?",
                    location.code(),
                    location.description(),
                    location.warehouseId(),
                    id
                );
            }
        } catch (DataIntegrityViolationException ex) {
            throw conflict("Location code or warehouse is invalid");
        }
        return new Location(id, location.code(), location.description(), location.warehouseId());
    }

    public void deleteLocation(Long id) {
        try {
            if (jdbc.update("delete from stock_location where id=?", id) == 0) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } catch (DataIntegrityViolationException ex) {
            throw conflict("Location is referenced by stock records");
        }
    }

    @Transactional(readOnly = true)
    public List<Balance> balances() {
        return jdbc.query(
            "select material_id,location_id,quantity from material_stock_balance order by material_id,location_id",
            (rs, row) -> new Balance(rs.getLong(1), rs.getLong(2), rs.getBigDecimal(3))
        );
    }

    @Transactional(readOnly = true)
    public List<Document> documents() {
        List<Document> result = new ArrayList<>();
        jdbc.query("select id,kind,status,original_document_id from material_stock_document order by id", rs -> {
            long id = rs.getLong(1);
            result.add(new Document(id, rs.getString(2), rs.getString(3), publicLines(id), rs.getObject(4, Long.class)));
        });
        return result;
    }

    private List<StoredLine> lines(long id) {
        return jdbc.query(
            "select id,material_id,location_id,quantity,procurement_id,snapshot_quantity,snapshot_revision,posted_delta " +
                "from material_stock_line where document_id=? order by material_id,location_id",
            (rs, row) ->
                new StoredLine(
                    rs.getLong(1),
                    rs.getLong(2),
                    rs.getLong(3),
                    rs.getBigDecimal(4),
                    rs.getObject(5, Long.class),
                    rs.getBigDecimal(6),
                    rs.getObject(7, Long.class),
                    rs.getBigDecimal(8)
                ),
            id
        );
    }

    private List<Line> publicLines(long id) {
        return lines(id)
            .stream()
            .map(l ->
                new Line(
                    l.materialId(),
                    l.locationId(),
                    l.quantity(),
                    l.procurementId(),
                    l.snapshotQuantity(),
                    l.snapshotRevision(),
                    l.postedDelta()
                )
            )
            .toList();
    }

    private Document lockedDocument(long id) {
        List<Document> documents = jdbc.query(
            "select id,kind,status,original_document_id from material_stock_document where id=? for update",
            (rs, row) -> new Document(rs.getLong(1), rs.getString(2), rs.getString(3), List.of(), rs.getObject(4, Long.class)),
            id
        );
        if (documents.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return documents.get(0);
    }

    private void lockMaterials(List<Long> ids) {
        ids.stream()
            .distinct()
            .sorted()
            .forEach(id -> {
                if (em.find(MaterialInventory.class, id, LockModeType.PESSIMISTIC_WRITE) == null) throw bad("Material not found");
            });
    }

    private void lockProcurements(List<Long> ids) {
        ids.stream()
            .distinct()
            .sorted()
            .forEach(id -> {
                if (em.find(ProcurementInformation.class, id, LockModeType.PESSIMISTIC_WRITE) == null) throw bad("Procurement not found");
            });
    }

    private Stock stock(Long material, Long location) {
        List<Stock> rows = jdbc.query(
            "select quantity,revision from material_stock_balance where material_id=? and location_id=? for update",
            (rs, row) -> new Stock(rs.getBigDecimal(1), rs.getLong(2)),
            material,
            location
        );
        return rows.isEmpty() ? new Stock(ZERO, 0) : rows.get(0);
    }

    private boolean referenced(String table, String column, Long id) {
        return !jdbc
            .query("select 1 from " + table + " where " + column + "=? limit 1 for update", (rs, row) -> rs.getInt(1), id)
            .isEmpty();
    }

    private void lockLocations(List<Long> ids) {
        ids.stream()
            .distinct()
            .sorted()
            .forEach(id -> {
                if (jdbc.query("select id from stock_location where id=? for update", (rs, row) -> rs.getLong(1), id).isEmpty()) throw bad(
                    "Location not found"
                );
            });
    }

    public Document saveDocument(Long id, Document input) {
        if (
            input == null ||
            input.kind() == null ||
            !Set.of("OPENING", "RECEIPT", "ISSUE", "COUNT").contains(input.kind()) ||
            input.lines() == null ||
            input.lines().isEmpty()
        ) throw bad("Document kind and lines are required");
        if (id != null) {
            Document existing = lockedDocument(id);
            if (!existing.status().equals("DRAFT")) throw conflict("Only drafts can be changed");
            if (
                existing.kind().equals("COUNT") &&
                lines(id)
                    .stream()
                    .anyMatch(l -> l.snapshotQuantity() == null || l.snapshotRevision() == null)
            ) throw conflict("Existing count snapshot is missing");
        }
        Set<String> pairs = new HashSet<>();
        List<Long> materials = new ArrayList<>();
        List<Long> procurements = new ArrayList<>();
        for (Line l : input.lines()) {
            if (l == null || l.materialId() == null || l.locationId() == null) throw bad("Material and location are required");
            BigDecimal q = amount(l.quantity());
            if (q.signum() < 0 || (q.signum() == 0 && !input.kind().equals("COUNT"))) throw bad("Invalid quantity");
            if (!pairs.add(l.materialId() + ":" + l.locationId())) throw bad("Duplicate material and location");
            if (l.procurementId() != null && !input.kind().equals("RECEIPT")) throw bad("Procurement is only valid on receipts");
            materials.add(l.materialId());
            if (l.procurementId() != null) procurements.add(l.procurementId());
        }
        lockMaterials(materials);
        lockProcurements(procurements);
        lockLocations(input.lines().stream().map(Line::locationId).toList());
        for (Line l : input.lines()) {
            if (l.procurementId() != null) {
                ProcurementInformation p = em.find(ProcurementInformation.class, l.procurementId());
                if (p.getMaterialInventory() == null || !l.materialId().equals(p.getMaterialInventory().getId())) throw bad(
                    "Procurement material does not match"
                );
            }
        }
        if (id == null) {
            id = insert("insert into material_stock_document (kind,status) values (?,?)", input.kind(), "DRAFT");
        } else {
            jdbc.update("update material_stock_document set kind=? where id=?", input.kind(), id);
            jdbc.update("delete from material_stock_line where document_id=?", id);
        }
        for (Line l : input.lines()) {
            Stock snapshot = null;
            if (input.kind().equals("COUNT")) {
                List<Stock> saved = jdbc.query(
                    "select snapshot_quantity,snapshot_revision from material_stock_count_snapshot where document_id=? and material_id=? and location_id=?",
                    (rs, row) -> new Stock(rs.getBigDecimal(1), rs.getLong(2)),
                    id,
                    l.materialId(),
                    l.locationId()
                );
                if (saved.isEmpty()) {
                    snapshot = stock(l.materialId(), l.locationId());
                    jdbc.update(
                        "insert into material_stock_count_snapshot (document_id,material_id,location_id,snapshot_quantity,snapshot_revision) values (?,?,?,?,?)",
                        id,
                        l.materialId(),
                        l.locationId(),
                        snapshot.quantity(),
                        snapshot.revision()
                    );
                } else snapshot = saved.get(0);
            }
            jdbc.update(
                "insert into material_stock_line (document_id,material_id,location_id,quantity,procurement_id,snapshot_quantity,snapshot_revision) values (?,?,?,?,?,?,?)",
                id,
                l.materialId(),
                l.locationId(),
                amount(l.quantity()),
                l.procurementId(),
                snapshot == null ? null : snapshot.quantity(),
                snapshot == null ? null : snapshot.revision()
            );
        }
        return new Document(id, input.kind(), "DRAFT", publicLines(id));
    }

    public void deleteDocument(long id) {
        if (!lockedDocument(id).status().equals("DRAFT")) throw conflict("Only drafts can be deleted");
        jdbc.update("delete from material_stock_line where document_id=?", id);
        jdbc.update("delete from material_stock_count_snapshot where document_id=?", id);
        jdbc.update("delete from material_stock_document where id=?", id);
    }

    public Document transition(long id, boolean reverse) {
        Document doc = lockedDocument(id);
        if (!doc.status().equals(reverse ? "POSTED" : "DRAFT")) throw conflict("Invalid document status");
        if (reverse && doc.originalDocumentId() != null) throw conflict("A reversal cannot be reversed");
        List<StoredLine> items = lines(id);
        if (items.isEmpty()) throw conflict("Document has no lines");
        lockMaterials(items.stream().map(StoredLine::materialId).toList());
        lockProcurements(items.stream().map(StoredLine::procurementId).filter(java.util.Objects::nonNull).toList());
        Long reversalId = reverse
            ? insert("insert into material_stock_document (kind,status,original_document_id) values (?,?,?)", doc.kind(), "POSTED", id)
            : null;
        for (StoredLine l : items) {
            MaterialInventory material = em.find(MaterialInventory.class, l.materialId());
            Stock old = stock(l.materialId(), l.locationId());
            BigDecimal delta;
            if (reverse) {
                if (l.postedDelta() == null) throw conflict("Posted stock delta is missing");
                delta = l.postedDelta().negate();
            } else if (doc.kind().equals("COUNT")) {
                if (l.snapshotRevision() == null || l.snapshotRevision() != old.revision()) throw conflict(
                    "Stock changed since count snapshot"
                );
                delta = l.quantity().subtract(old.quantity());
            } else delta = doc.kind().equals("ISSUE") ? l.quantity().negate() : l.quantity();
            BigDecimal next = amount(old.quantity().add(delta));
            if (next.signum() < 0) throw conflict("Insufficient location stock");
            BigDecimal total = material.getAvailableStock();
            if (total == null) throw conflict("Material total stock is unknown");
            if (doc.kind().equals("OPENING")) {
                BigDecimal allocated = jdbc
                    .query(
                        "select quantity from material_stock_balance where material_id=? for update",
                        (rs, row) -> rs.getBigDecimal(1),
                        l.materialId()
                    )
                    .stream()
                    .reduce(ZERO, BigDecimal::add);
                if (allocated.add(delta).compareTo(total) > 0) throw conflict("Opening exceeds unallocated stock");
            } else {
                BigDecimal nextTotal = amount(total.add(delta));
                if (nextTotal.signum() < 0) throw conflict("Insufficient total stock");
                material.setAvailableStock(nextTotal);
            }
            if (l.procurementId() != null) {
                ProcurementInformation p = em.find(ProcurementInformation.class, l.procurementId());
                if (p.getMaterialInventory() == null || !l.materialId().equals(p.getMaterialInventory().getId())) throw conflict(
                    "Procurement material does not match"
                );
                if (p.getInstocked() == null || p.getQuantity() == null) throw conflict("Procurement quantities are unknown");
                BigDecimal received = amount(p.getInstocked().add(reverse ? l.quantity().negate() : l.quantity()));
                if (received.signum() < 0 || received.compareTo(p.getQuantity()) > 0) throw conflict("Procurement quantity exceeded");
                p.setInstocked(received);
            }
            if (delta.signum() != 0) {
                int changed = jdbc.update(
                    "update material_stock_balance set quantity=?,revision=revision+1 where material_id=? and location_id=?",
                    next,
                    l.materialId(),
                    l.locationId()
                );
                if (changed == 0) jdbc.update(
                    "insert into material_stock_balance (material_id,location_id,quantity,revision) values (?,?,?,?)",
                    l.materialId(),
                    l.locationId(),
                    next,
                    1
                );
            }
            if (!reverse) jdbc.update("update material_stock_line set posted_delta=? where id=?", delta, l.id());
            else jdbc.update(
                "insert into material_stock_line (document_id,material_id,location_id,quantity,procurement_id,snapshot_quantity,snapshot_revision,posted_delta) values (?,?,?,?,?,?,?,?)",
                reversalId,
                l.materialId(),
                l.locationId(),
                l.quantity(),
                l.procurementId(),
                l.snapshotQuantity(),
                l.snapshotRevision(),
                delta
            );
        }
        String status = reverse ? "REVERSED" : "POSTED";
        jdbc.update("update material_stock_document set status=? where id=?", status, id);
        return reverse
            ? new Document(reversalId, doc.kind(), "POSTED", publicLines(reversalId), id)
            : new Document(id, doc.kind(), status, publicLines(id));
    }

    public Reconciliation reconcileMaterial(long id, ReconciliationRequest input) {
        BigDecimal quantity = reconciliationQuantity(input);
        String actor = actor();
        MaterialInventory material = em.find(MaterialInventory.class, id, LockModeType.PESSIMISTIC_WRITE);
        if (material == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        if (material.getAvailableStock() != null) throw conflict("Material stock is already known");
        if (
            referenced("material_stock_balance", "material_id", id) ||
            referenced("material_stock_line", "material_id", id) ||
            referenced("material_stock_count_snapshot", "material_id", id)
        ) throw conflict("Material already has stock records");
        Reconciliation result = auditReconciliation("MATERIAL", id, quantity, actor);
        material.setAvailableStock(quantity);
        return result;
    }

    public Reconciliation reconcileProcurement(long id, ReconciliationRequest input) {
        BigDecimal quantity = reconciliationQuantity(input);
        String actor = actor();
        ProcurementInformation procurement = em.find(ProcurementInformation.class, id, LockModeType.PESSIMISTIC_WRITE);
        if (procurement == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        if (procurement.getInstocked() != null) throw conflict("Procurement received quantity is already known");
        if (procurement.getQuantity() == null || quantity.compareTo(procurement.getQuantity()) > 0) throw conflict(
            "Known procurement quantity must not be exceeded"
        );
        Reconciliation result = auditReconciliation("PROCUREMENT", id, quantity, actor);
        procurement.setInstocked(quantity);
        return result;
    }

    private BigDecimal reconciliationQuantity(ReconciliationRequest input) {
        BigDecimal quantity = amount(input == null ? null : input.quantity());
        if (quantity.signum() < 0) throw bad("Reconciliation quantity cannot be negative");
        return quantity;
    }

    private String actor() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) throw new AccessDeniedException(
            "Authenticated operator is required"
        );
        return SecurityUtils.getCurrentUserLogin()
            .filter(s -> !s.isBlank() && s.length() <= 255)
            .orElseThrow(() -> new AccessDeniedException("Authenticated operator is required"));
    }

    private Reconciliation auditReconciliation(String type, long entityId, BigDecimal quantity, String actor) {
        Instant at = Instant.now();
        long id = insert(
            "insert into material_stock_reconciliation (entity_type,entity_id,previous_value_known,previous_quantity,quantity,reconciled_by,reconciled_at) values (?,?,?,?,?,?,?)",
            type,
            entityId,
            false,
            null,
            quantity,
            actor,
            Timestamp.from(at)
        );
        return new Reconciliation(id, type, entityId, quantity, actor, at);
    }
}
