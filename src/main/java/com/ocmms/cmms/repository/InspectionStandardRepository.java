package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.InspectionStandard;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the InspectionStandard entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface InspectionStandardRepository extends JpaRepository<InspectionStandard, Long> {}
