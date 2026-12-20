package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.AbcIndicator;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AbcIndicator entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface AbcIndicatorRepository extends JpaRepository<AbcIndicator, Long>, JpaSpecificationExecutor<AbcIndicator> {}
