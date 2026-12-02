package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkShift;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkShift entity.
 */
@SuppressWarnings("unused")
@Repository
public interface WorkShiftRepository extends JpaRepository<WorkShift, Long>, JpaSpecificationExecutor<WorkShift> {}
