package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.domain.WorkTaskAttachment;
import com.ocmms.cmms.repository.WorkTaskAttachmentRepository;
import com.ocmms.cmms.repository.WorkTaskAttachmentRepository.AttachmentSummary;
import com.ocmms.cmms.repository.WorkTaskRepository;
import com.ocmms.cmms.security.SecurityUtils;
import java.io.IOException;
import java.time.Instant;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class WorkTaskAttachmentService {

    private final WorkTaskAttachmentRepository attachments;
    private final WorkTaskRepository workTasks;

    public WorkTaskAttachmentService(WorkTaskAttachmentRepository attachments, WorkTaskRepository workTasks) {
        this.attachments = attachments;
        this.workTasks = workTasks;
    }

    public record Attachment(Long id, String fileName, String description, String contentType, String uploadedBy, Instant uploadedAt) {}

    public record AttachmentContent(String fileName, String contentType, byte[] content) {}

    @Transactional(readOnly = true)
    public List<AttachmentSummary> list(Long workTaskId) {
        if (!workTasks.existsById(workTaskId)) throw notFound();
        return attachments.findByWorkTaskIdOrderById(workTaskId);
    }

    public Attachment upload(Long workTaskId, String description, MultipartFile file) throws IOException {
        WorkTask task = workTasks.findById(workTaskId).orElseThrow(WorkTaskAttachmentService::notFound);
        if (description == null || description.isBlank() || description.trim().length() > 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Description must be between 1 and 500 characters");
        }
        String uploadedBy = SecurityUtils.getCurrentUserLogin().orElseThrow(() ->
            new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication required")
        );
        ValidatedUpload upload = ValidatedUpload.from(file);
        WorkTaskAttachment attachment = new WorkTaskAttachment();
        attachment.setWorkTask(task);
        attachment.setFileName(upload.fileName());
        attachment.setDescription(description.trim());
        attachment.setContentType(upload.contentType());
        attachment.setContent(upload.content());
        attachment.setUploadedBy(uploadedBy);
        attachment.setUploadedAt(Instant.now());
        attachments.saveAndFlush(attachment);
        return new Attachment(
            attachment.getId(),
            attachment.getFileName(),
            attachment.getDescription(),
            attachment.getContentType(),
            attachment.getUploadedBy(),
            attachment.getUploadedAt()
        );
    }

    @Transactional(readOnly = true)
    public AttachmentContent download(Long workTaskId, Long attachmentId) {
        WorkTaskAttachment attachment = attachments
            .findByIdAndWorkTaskId(attachmentId, workTaskId)
            .orElseThrow(WorkTaskAttachmentService::notFound);
        return new AttachmentContent(attachment.getFileName(), attachment.getContentType(), attachment.getContent());
    }

    private static ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Work task or attachment not found");
    }
}
