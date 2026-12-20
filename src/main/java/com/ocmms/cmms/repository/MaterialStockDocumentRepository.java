package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialStockDocument;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialStockDocument entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface MaterialStockDocumentRepository extends JpaRepository<MaterialStockDocument, Long> {}
