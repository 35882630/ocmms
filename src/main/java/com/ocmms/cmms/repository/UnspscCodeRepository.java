package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.UnspscCode;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the UnspscCode entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface UnspscCodeRepository extends JpaRepository<UnspscCode, Long>, JpaSpecificationExecutor<UnspscCode> {}
