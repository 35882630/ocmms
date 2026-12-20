package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.IncidentCategory;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the IncidentCategory entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface IncidentCategoryRepository extends JpaRepository<IncidentCategory, Long>, JpaSpecificationExecutor<IncidentCategory> {}
