package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialStockReconciliation;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialStockReconciliation entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface MaterialStockReconciliationRepository extends JpaRepository<MaterialStockReconciliation, Long> {}
