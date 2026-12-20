package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaintenanceChecklist;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MaintenanceChecklistRepository extends JpaRepository<MaintenanceChecklist, Long> {
    Optional<MaintenanceChecklist> findByExecutionId(Long executionId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from MaintenanceChecklist c where c.execution.id = :executionId")
    Optional<MaintenanceChecklist> findLockedByExecutionId(@Param("executionId") Long executionId);
}
