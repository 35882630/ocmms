package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.IncidentSeverity;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the IncidentSeverity entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface IncidentSeverityRepository extends JpaRepository<IncidentSeverity, Long>, JpaSpecificationExecutor<IncidentSeverity> {}
