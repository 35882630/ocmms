package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SolarPanelModel;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SolarPanelModel entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface SolarPanelModelRepository extends JpaRepository<SolarPanelModel, Long> {}
