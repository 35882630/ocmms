package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ArtemisConfiguration;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ArtemisConfiguration entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ArtemisConfigurationRepository
    extends JpaRepository<ArtemisConfiguration, Long>, JpaSpecificationExecutor<ArtemisConfiguration> {}
