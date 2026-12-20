package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.AssetStatus;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AssetStatus entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface AssetStatusRepository extends JpaRepository<AssetStatus, Long>, JpaSpecificationExecutor<AssetStatus> {}
