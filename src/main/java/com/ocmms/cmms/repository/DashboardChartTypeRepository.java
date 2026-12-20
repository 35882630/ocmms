package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.DashboardChartType;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DashboardChartType entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface DashboardChartTypeRepository
    extends JpaRepository<DashboardChartType, Long>, JpaSpecificationExecutor<DashboardChartType> {}
