package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.InstockType;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the InstockType entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface InstockTypeRepository extends JpaRepository<InstockType, Long>, JpaSpecificationExecutor<InstockType> {}
