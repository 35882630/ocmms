package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.OtTagConfigurationDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.OtTagConfiguration}.
 */
public interface OtTagConfigurationService {
    /**
     * Save a otTagConfiguration.
     *
     * @param otTagConfigurationDTO the entity to save.
     * @return the persisted entity.
     */
    OtTagConfigurationDTO save(OtTagConfigurationDTO otTagConfigurationDTO);

    /**
     * Updates a otTagConfiguration.
     *
     * @param otTagConfigurationDTO the entity to update.
     * @return the persisted entity.
     */
    OtTagConfigurationDTO update(OtTagConfigurationDTO otTagConfigurationDTO);

    /**
     * Partially updates a otTagConfiguration.
     *
     * @param otTagConfigurationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<OtTagConfigurationDTO> partialUpdate(OtTagConfigurationDTO otTagConfigurationDTO);

    /**
     * Get all the otTagConfigurations with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<OtTagConfigurationDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" otTagConfiguration.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<OtTagConfigurationDTO> findOne(Long id);

    /**
     * Delete the "id" otTagConfiguration.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
