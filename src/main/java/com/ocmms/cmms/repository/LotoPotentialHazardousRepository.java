package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.LotoPotentialHazardous;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the LotoPotentialHazardous entity.
 */
@SuppressWarnings("unused")
@Repository
public interface LotoPotentialHazardousRepository
    extends JpaRepository<LotoPotentialHazardous, Long>, JpaSpecificationExecutor<LotoPotentialHazardous> {}
