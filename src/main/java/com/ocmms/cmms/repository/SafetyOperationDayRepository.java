package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SafetyOperationDay;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SafetyOperationDay entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface SafetyOperationDayRepository
    extends JpaRepository<SafetyOperationDay, Long>, JpaSpecificationExecutor<SafetyOperationDay> {}
