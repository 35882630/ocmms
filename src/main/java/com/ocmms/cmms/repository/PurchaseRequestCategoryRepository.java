package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.PurchaseRequestCategory;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PurchaseRequestCategory entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PurchaseRequestCategoryRepository
    extends JpaRepository<PurchaseRequestCategory, Long>, JpaSpecificationExecutor<PurchaseRequestCategory> {}
