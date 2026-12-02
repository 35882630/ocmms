package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ArtemisConfigurationDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ArtemisConfiguration}.
 */
public interface ArtemisConfigurationService {
    /**
     * Save a artemisConfiguration.
     *
     * @param artemisConfigurationDTO the entity to save.
     * @return the persisted entity.
     */
    ArtemisConfigurationDTO save(ArtemisConfigurationDTO artemisConfigurationDTO);

    /**
     * Updates a artemisConfiguration.
     *
     * @param artemisConfigurationDTO the entity to update.
     * @return the persisted entity.
     */
    ArtemisConfigurationDTO update(ArtemisConfigurationDTO artemisConfigurationDTO);

    /**
     * Partially updates a artemisConfiguration.
     *
     * @param artemisConfigurationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ArtemisConfigurationDTO> partialUpdate(ArtemisConfigurationDTO artemisConfigurationDTO);

    /**
     * Get the "id" artemisConfiguration.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ArtemisConfigurationDTO> findOne(Long id);

    /**
     * Delete the "id" artemisConfiguration.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
