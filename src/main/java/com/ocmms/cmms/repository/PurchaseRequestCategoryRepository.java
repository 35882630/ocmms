package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.PurchaseRequestCategory;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PurchaseRequestCategory entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface PurchaseRequestCategoryRepository
    extends JpaRepository<PurchaseRequestCategory, Long>, JpaSpecificationExecutor<PurchaseRequestCategory> {}
