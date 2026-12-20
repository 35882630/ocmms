package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.UnitOfMeasure;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the UnitOfMeasure entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface UnitOfMeasureRepository extends JpaRepository<UnitOfMeasure, Long>, JpaSpecificationExecutor<UnitOfMeasure> {}
