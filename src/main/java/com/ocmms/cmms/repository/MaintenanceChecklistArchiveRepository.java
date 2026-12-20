package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaintenanceChecklistArchive;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceChecklistArchiveRepository extends JpaRepository<MaintenanceChecklistArchive, Long> {
    interface ArchiveSummary {
        Long getId();
        String getFileName();
        String getContentType();
        String getUploadedBy();
        Instant getUploadedAt();
    }

    List<ArchiveSummary> findByChecklistIdOrderById(Long checklistId);
    boolean existsByChecklistId(Long checklistId);
    Optional<MaintenanceChecklistArchive> findByIdAndChecklistExecutionId(Long id, Long executionId);
}
