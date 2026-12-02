package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialCategory;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialCategory entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MaterialCategoryRepository extends JpaRepository<MaterialCategory, Long>, JpaSpecificationExecutor<MaterialCategory> {}
