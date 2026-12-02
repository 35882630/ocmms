package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SolarPowerStation;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SolarPowerStation entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SolarPowerStationRepository extends JpaRepository<SolarPowerStation, Long>, JpaSpecificationExecutor<SolarPowerStation> {}
