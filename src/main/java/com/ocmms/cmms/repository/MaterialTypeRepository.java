package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialType;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialType entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MaterialTypeRepository extends JpaRepository<MaterialType, Long>, JpaSpecificationExecutor<MaterialType> {}
