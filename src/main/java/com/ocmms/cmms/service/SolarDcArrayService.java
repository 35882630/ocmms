package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.SolarDcArrayDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.SolarDcArray}.
 */
public interface SolarDcArrayService {
    /**
     * Save a solarDcArray.
     *
     * @param solarDcArrayDTO the entity to save.
     * @return the persisted entity.
     */
    SolarDcArrayDTO save(SolarDcArrayDTO solarDcArrayDTO);

    /**
     * Updates a solarDcArray.
     *
     * @param solarDcArrayDTO the entity to update.
     * @return the persisted entity.
     */
    SolarDcArrayDTO update(SolarDcArrayDTO solarDcArrayDTO);

    /**
     * Partially updates a solarDcArray.
     *
     * @param solarDcArrayDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SolarDcArrayDTO> partialUpdate(SolarDcArrayDTO solarDcArrayDTO);

    /**
     * Get all the solarDcArrays.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SolarDcArrayDTO> findAll(Pageable pageable);

    /**
     * Get all the solarDcArrays with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SolarDcArrayDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" solarDcArray.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SolarDcArrayDTO> findOne(Long id);

    /**
     * Delete the "id" solarDcArray.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
