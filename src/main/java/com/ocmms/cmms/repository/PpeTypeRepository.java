package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.PpeType;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PpeType entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface PpeTypeRepository extends JpaRepository<PpeType, Long>, JpaSpecificationExecutor<PpeType> {}
