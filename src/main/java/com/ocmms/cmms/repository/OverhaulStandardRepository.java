package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OverhaulStandard;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OverhaulStandard entity.
 */
@SuppressWarnings("unused")
@Repository
public interface OverhaulStandardRepository extends JpaRepository<OverhaulStandard, Long> {}
