package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OnSiteHeadCount;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OnSiteHeadCount entity.
 */
@SuppressWarnings("unused")
@Repository
public interface OnSiteHeadCountRepository extends JpaRepository<OnSiteHeadCount, Long>, JpaSpecificationExecutor<OnSiteHeadCount> {}
