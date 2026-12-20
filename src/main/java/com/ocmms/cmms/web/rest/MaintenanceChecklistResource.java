package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.service.MaintenanceChecklistReport;
import com.ocmms.cmms.service.MaintenanceChecklistService;
import com.ocmms.cmms.service.MaintenanceChecklistService.ArchiveContent;
import com.ocmms.cmms.service.MaintenanceChecklistService.Checklist;
import com.ocmms.cmms.service.MaintenanceChecklistService.Draft;
import jakarta.validation.Valid;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import net.sf.jasperreports.engine.JRException;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/maintenance-executions/{executionId}/checklist")
public class MaintenanceChecklistResource {

    private final MaintenanceChecklistService service;
    private final MaintenanceChecklistReport report;

    public MaintenanceChecklistResource(MaintenanceChecklistService service, MaintenanceChecklistReport report) {
        this.service = service;
        this.report = report;
    }

    @GetMapping
    public ResponseEntity<Checklist> get(@PathVariable Long executionId) {
        Checklist checklist = service.get(executionId);
        return checklist == null ? ResponseEntity.noContent().build() : ResponseEntity.ok(checklist);
    }

    @PostMapping
    public Checklist create(@PathVariable Long executionId) {
        return service.create(executionId);
    }

    @PutMapping
    public Checklist save(@PathVariable Long executionId, @Valid @RequestBody Draft draft) {
        return service.save(executionId, draft);
    }

    @PostMapping("/complete")
    public Checklist complete(@PathVariable Long executionId, @RequestBody Version version) {
        return service.complete(executionId, version.version());
    }

    public record Version(long version) {}

    @PostMapping(value = "/archives", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Checklist upload(@PathVariable Long executionId, @RequestParam("file") MultipartFile file) throws IOException {
        return service.upload(executionId, file);
    }

    @GetMapping("/archives/{archiveId}")
    public ResponseEntity<byte[]> download(@PathVariable Long executionId, @PathVariable Long archiveId) {
        ArchiveContent file = service.archive(executionId, archiveId);
        return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(file.contentType()))
            .header(
                HttpHeaders.CONTENT_DISPOSITION,
                ContentDisposition.attachment().filename(file.fileName(), StandardCharsets.UTF_8).build().toString()
            )
            .header("X-Content-Type-Options", "nosniff")
            .body(file.content());
    }

    @GetMapping("/blank.pdf")
    public ResponseEntity<byte[]> blank(@PathVariable Long executionId) throws JRException {
        return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_PDF)
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"maintenance-checklist.pdf\"")
            .body(report.blank(service.executionCode(executionId)));
    }
}
