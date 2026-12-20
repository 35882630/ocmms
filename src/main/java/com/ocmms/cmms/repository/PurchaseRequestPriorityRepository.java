package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.PurchaseRequestPriority;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PurchaseRequestPriority entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface PurchaseRequestPriorityRepository
    extends JpaRepository<PurchaseRequestPriority, Long>, JpaSpecificationExecutor<PurchaseRequestPriority> {}
