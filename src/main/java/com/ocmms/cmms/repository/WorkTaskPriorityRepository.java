package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkTaskPriority;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkTaskPriority entity.
 */
@SuppressWarnings("unused")
@Repository
public interface WorkTaskPriorityRepository extends JpaRepository<WorkTaskPriority, Long>, JpaSpecificationExecutor<WorkTaskPriority> {}
