package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.MaintenanceChecklist;
import com.ocmms.cmms.domain.MaintenanceChecklistArchive;
import com.ocmms.cmms.domain.MaintenanceChecklistItem;
import com.ocmms.cmms.domain.MaintenanceChecklistItem.RestorationStatus;
import com.ocmms.cmms.domain.MaintenanceExecution;
import com.ocmms.cmms.repository.MaintenanceChecklistArchiveRepository;
import com.ocmms.cmms.repository.MaintenanceChecklistRepository;
import com.ocmms.cmms.security.SecurityUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class MaintenanceChecklistService {

    private final MaintenanceChecklistRepository checklists;
    private final MaintenanceChecklistArchiveRepository archives;
    private final EntityManager entityManager;

    public MaintenanceChecklistService(
        MaintenanceChecklistRepository checklists,
        MaintenanceChecklistArchiveRepository archives,
        EntityManager entityManager
    ) {
        this.checklists = checklists;
        this.archives = archives;
        this.entityManager = entityManager;
    }

    public record Item(
        @Size(max = 255) String controlPoint,
        @Size(max = 500) String originalState,
        @Size(max = 500) String actionTaken,
        @Size(max = 100) String operatorName,
        @NotNull RestorationStatus restorationStatus,
        @Size(max = 500) String actualState,
        @Size(max = 100) String checkerName,
        LocalDateTime checkedAt,
        @Size(max = 1000) String remarks
    ) {}

    public record Draft(long version, @NotNull @Size(max = 200) List<@NotNull @Valid Item> items) {}

    public record Archive(Long id, String fileName, String contentType, String uploadedBy, Instant uploadedAt) {}

    public record ArchiveContent(String fileName, String contentType, byte[] content) {}

    public record Checklist(Long id, long version, Instant completedAt, String completedBy, List<Item> items, List<Archive> archives) {}

    @Transactional(readOnly = true)
    public Checklist get(Long executionId) {
        execution(executionId, false);
        return checklists.findByExecutionId(executionId).map(this::dto).orElse(null);
    }

    public Checklist create(Long executionId) {
        MaintenanceExecution execution = execution(executionId, true);
        if (checklists.findByExecutionId(executionId).isPresent()) throw conflict("Checklist already exists");
        MaintenanceChecklist checklist = new MaintenanceChecklist();
        checklist.setExecution(execution);
        checklists.saveAndFlush(checklist);
        return dto(checklist);
    }

    public Checklist save(Long executionId, Draft draft) {
        MaintenanceChecklist checklist = editable(executionId, draft.version());
        checklist.getItems().clear();
        for (Item value : draft.items()) {
            MaintenanceChecklistItem item = new MaintenanceChecklistItem();
            item.setChecklist(checklist);
            item.setItemOrder(checklist.getItems().size());
            item.setControlPoint(value.controlPoint());
            item.setOriginalState(value.originalState());
            item.setActionTaken(value.actionTaken());
            item.setOperatorName(value.operatorName());
            item.setRestorationStatus(value.restorationStatus());
            item.setActualState(value.actualState());
            item.setCheckerName(value.checkerName());
            item.setCheckedAt(value.checkedAt());
            item.setRemarks(value.remarks());
            checklist.getItems().add(item);
        }
        checklist.advanceVersion();
        checklists.saveAndFlush(checklist);
        return dto(checklist);
    }

    public Checklist upload(Long executionId, MultipartFile file) throws IOException {
        MaintenanceChecklist checklist = locked(executionId);
        ensureOpen(checklist);
        ValidatedUpload upload = ValidatedUpload.from(file);
        MaintenanceChecklistArchive archive = new MaintenanceChecklistArchive();
        archive.setChecklist(checklist);
        archive.setFileName(upload.fileName());
        archive.setContentType(upload.contentType());
        archive.setContent(upload.content());
        archive.setUploadedBy(currentUser());
        archive.setUploadedAt(Instant.now());
        archives.saveAndFlush(archive);
        return dto(checklist);
    }

    public Checklist complete(Long executionId, long version) {
        MaintenanceChecklist checklist = editable(executionId, version);
        if (checklist.getItems().isEmpty()) throw badRequest("At least one checklist item is required");
        for (MaintenanceChecklistItem item : checklist.getItems()) {
            if (
                item.getRestorationStatus() != RestorationStatus.RESTORED ||
                blank(item.getControlPoint()) ||
                blank(item.getOriginalState()) ||
                blank(item.getActionTaken()) ||
                blank(item.getOperatorName()) ||
                blank(item.getActualState()) ||
                blank(item.getCheckerName()) ||
                item.getCheckedAt() == null
            ) throw badRequest("Every item must include its operation and restoration confirmation");
        }
        if (!archives.existsByChecklistId(checklist.getId())) throw badRequest("The signed original checklist must be uploaded");
        checklist.setCompletedAt(Instant.now());
        checklist.setCompletedBy(currentUser());
        checklist.advanceVersion();
        checklists.saveAndFlush(checklist);
        return dto(checklist);
    }

    @Transactional(readOnly = true)
    public ArchiveContent archive(Long executionId, Long archiveId) {
        MaintenanceChecklistArchive file = archives
            .findByIdAndChecklistExecutionId(archiveId, executionId)
            .orElseThrow(() -> notFound("Archive not found"));
        return new ArchiveContent(file.getFileName(), file.getContentType(), file.getContent());
    }

    @Transactional(readOnly = true)
    public String executionCode(Long executionId) {
        return execution(executionId, false).getExecutionCode();
    }

    private MaintenanceExecution execution(Long id, boolean lock) {
        MaintenanceExecution execution = lock
            ? entityManager.find(MaintenanceExecution.class, id, LockModeType.PESSIMISTIC_WRITE)
            : entityManager.find(MaintenanceExecution.class, id);
        if (execution == null) throw notFound("Maintenance execution not found");
        return execution;
    }

    private MaintenanceChecklist locked(Long executionId) {
        return checklists.findLockedByExecutionId(executionId).orElseThrow(() -> notFound("Checklist not found"));
    }

    private MaintenanceChecklist editable(Long executionId, long version) {
        MaintenanceChecklist checklist = locked(executionId);
        ensureOpen(checklist);
        if (checklist.getVersion() != version) throw conflict("Checklist has changed; reload it before saving");
        return checklist;
    }

    private static void ensureOpen(MaintenanceChecklist checklist) {
        if (checklist.getCompletedAt() != null) throw conflict("Completed checklists cannot be changed");
    }

    private Checklist dto(MaintenanceChecklist checklist) {
        List<Item> items = checklist
            .getItems()
            .stream()
            .map(item ->
                new Item(
                    item.getControlPoint(),
                    item.getOriginalState(),
                    item.getActionTaken(),
                    item.getOperatorName(),
                    item.getRestorationStatus(),
                    item.getActualState(),
                    item.getCheckerName(),
                    item.getCheckedAt(),
                    item.getRemarks()
                )
            )
            .toList();
        List<Archive> files = archives
            .findByChecklistIdOrderById(checklist.getId())
            .stream()
            .map(file -> new Archive(file.getId(), file.getFileName(), file.getContentType(), file.getUploadedBy(), file.getUploadedAt()))
            .toList();
        return new Checklist(
            checklist.getId(),
            checklist.getVersion(),
            checklist.getCompletedAt(),
            checklist.getCompletedBy(),
            items,
            files
        );
    }

    private static boolean blank(String value) {
        return value == null || value.isBlank();
    }

    private static String currentUser() {
        return SecurityUtils.getCurrentUserLogin().orElseThrow(() ->
            new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication required")
        );
    }

    private static ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }

    private static ResponseStatusException conflict(String message) {
        return new ResponseStatusException(HttpStatus.CONFLICT, message);
    }

    private static ResponseStatusException notFound(String message) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, message);
    }
}
