package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WaterIntensityDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WaterIntensity}.
 */
public interface WaterIntensityService {
    /**
     * Save a waterIntensity.
     *
     * @param waterIntensityDTO the entity to save.
     * @return the persisted entity.
     */
    WaterIntensityDTO save(WaterIntensityDTO waterIntensityDTO);

    /**
     * Updates a waterIntensity.
     *
     * @param waterIntensityDTO the entity to update.
     * @return the persisted entity.
     */
    WaterIntensityDTO update(WaterIntensityDTO waterIntensityDTO);

    /**
     * Partially updates a waterIntensity.
     *
     * @param waterIntensityDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WaterIntensityDTO> partialUpdate(WaterIntensityDTO waterIntensityDTO);

    /**
     * Get all the waterIntensities with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WaterIntensityDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" waterIntensity.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WaterIntensityDTO> findOne(Long id);

    /**
     * Delete the "id" waterIntensity.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
