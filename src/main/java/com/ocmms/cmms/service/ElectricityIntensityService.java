package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ElectricityIntensityDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ElectricityIntensity}.
 */
public interface ElectricityIntensityService {
    /**
     * Save a electricityIntensity.
     *
     * @param electricityIntensityDTO the entity to save.
     * @return the persisted entity.
     */
    ElectricityIntensityDTO save(ElectricityIntensityDTO electricityIntensityDTO);

    /**
     * Updates a electricityIntensity.
     *
     * @param electricityIntensityDTO the entity to update.
     * @return the persisted entity.
     */
    ElectricityIntensityDTO update(ElectricityIntensityDTO electricityIntensityDTO);

    /**
     * Partially updates a electricityIntensity.
     *
     * @param electricityIntensityDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ElectricityIntensityDTO> partialUpdate(ElectricityIntensityDTO electricityIntensityDTO);

    /**
     * Get all the electricityIntensities with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ElectricityIntensityDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" electricityIntensity.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ElectricityIntensityDTO> findOne(Long id);

    /**
     * Delete the "id" electricityIntensity.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
