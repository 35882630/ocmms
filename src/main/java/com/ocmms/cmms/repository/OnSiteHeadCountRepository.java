package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OnSiteHeadCount;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OnSiteHeadCount entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface OnSiteHeadCountRepository extends JpaRepository<OnSiteHeadCount, Long>, JpaSpecificationExecutor<OnSiteHeadCount> {}
