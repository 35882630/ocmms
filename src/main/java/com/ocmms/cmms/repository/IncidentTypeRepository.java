package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.IncidentType;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the IncidentType entity.
 */
@SuppressWarnings("unused")
@Repository
public interface IncidentTypeRepository extends JpaRepository<IncidentType, Long>, JpaSpecificationExecutor<IncidentType> {}
