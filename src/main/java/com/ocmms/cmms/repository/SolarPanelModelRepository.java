package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SolarPanelModel;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SolarPanelModel entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SolarPanelModelRepository extends JpaRepository<SolarPanelModel, Long> {}
