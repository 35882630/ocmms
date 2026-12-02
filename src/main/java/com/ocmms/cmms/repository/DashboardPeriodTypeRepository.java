package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.DashboardPeriodType;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DashboardPeriodType entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DashboardPeriodTypeRepository
    extends JpaRepository<DashboardPeriodType, Long>, JpaSpecificationExecutor<DashboardPeriodType> {}
