package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaintenanceStandard;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaintenanceStandard entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MaintenanceStandardRepository extends JpaRepository<MaintenanceStandard, Long> {}
