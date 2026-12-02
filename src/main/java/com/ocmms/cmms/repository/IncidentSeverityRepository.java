package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.IncidentSeverity;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the IncidentSeverity entity.
 */
@SuppressWarnings("unused")
@Repository
public interface IncidentSeverityRepository extends JpaRepository<IncidentSeverity, Long>, JpaSpecificationExecutor<IncidentSeverity> {}
