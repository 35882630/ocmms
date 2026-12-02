package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.PlantLocationDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.PlantLocation}.
 */
public interface PlantLocationService {
    /**
     * Save a plantLocation.
     *
     * @param plantLocationDTO the entity to save.
     * @return the persisted entity.
     */
    PlantLocationDTO save(PlantLocationDTO plantLocationDTO);

    /**
     * Updates a plantLocation.
     *
     * @param plantLocationDTO the entity to update.
     * @return the persisted entity.
     */
    PlantLocationDTO update(PlantLocationDTO plantLocationDTO);

    /**
     * Partially updates a plantLocation.
     *
     * @param plantLocationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PlantLocationDTO> partialUpdate(PlantLocationDTO plantLocationDTO);

    /**
     * Get all the plantLocations with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<PlantLocationDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" plantLocation.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PlantLocationDTO> findOne(Long id);

    /**
     * Delete the "id" plantLocation.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
