package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialType;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialType entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface MaterialTypeRepository extends JpaRepository<MaterialType, Long>, JpaSpecificationExecutor<MaterialType> {}
