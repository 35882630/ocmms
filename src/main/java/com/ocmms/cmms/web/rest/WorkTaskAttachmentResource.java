package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkTaskAttachmentRepository.AttachmentSummary;
import com.ocmms.cmms.service.WorkTaskAttachmentService;
import com.ocmms.cmms.service.WorkTaskAttachmentService.Attachment;
import com.ocmms.cmms.service.WorkTaskAttachmentService.AttachmentContent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/work-tasks/{workTaskId}/attachments")
public class WorkTaskAttachmentResource {

    private final WorkTaskAttachmentService service;

    public WorkTaskAttachmentResource(WorkTaskAttachmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<AttachmentSummary> list(@PathVariable Long workTaskId) {
        return service.list(workTaskId);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Attachment upload(
        @PathVariable Long workTaskId,
        @RequestParam("description") String description,
        @RequestParam("file") MultipartFile file
    ) throws IOException {
        return service.upload(workTaskId, description, file);
    }

    @GetMapping("/{attachmentId}")
    public ResponseEntity<byte[]> download(@PathVariable Long workTaskId, @PathVariable Long attachmentId) {
        AttachmentContent file = service.download(workTaskId, attachmentId);
        return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(file.contentType()))
            .header(
                HttpHeaders.CONTENT_DISPOSITION,
                ContentDisposition.attachment().filename(file.fileName(), StandardCharsets.UTF_8).build().toString()
            )
            .header("X-Content-Type-Options", "nosniff")
            .body(file.content());
    }
}
