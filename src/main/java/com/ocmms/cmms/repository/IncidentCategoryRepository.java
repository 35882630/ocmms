package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.IncidentCategory;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the IncidentCategory entity.
 */
@SuppressWarnings("unused")
@Repository
public interface IncidentCategoryRepository extends JpaRepository<IncidentCategory, Long>, JpaSpecificationExecutor<IncidentCategory> {}
