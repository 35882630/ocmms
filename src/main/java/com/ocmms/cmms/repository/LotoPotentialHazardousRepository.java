package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.LotoPotentialHazardous;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the LotoPotentialHazardous entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface LotoPotentialHazardousRepository
    extends JpaRepository<LotoPotentialHazardous, Long>, JpaSpecificationExecutor<LotoPotentialHazardous> {}
