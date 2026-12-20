package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkTaskAttachment;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkTaskAttachmentRepository extends JpaRepository<WorkTaskAttachment, Long> {
    interface AttachmentSummary {
        Long getId();
        String getFileName();
        String getDescription();
        String getContentType();
        String getUploadedBy();
        Instant getUploadedAt();
    }

    List<AttachmentSummary> findByWorkTaskIdOrderById(Long workTaskId);
    Optional<WorkTaskAttachment> findByIdAndWorkTaskId(Long id, Long workTaskId);
}
