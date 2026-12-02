package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.DoorAccessEventDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.DoorAccessEvent}.
 */
public interface DoorAccessEventService {
    /**
     * Save a doorAccessEvent.
     *
     * @param doorAccessEventDTO the entity to save.
     * @return the persisted entity.
     */
    DoorAccessEventDTO save(DoorAccessEventDTO doorAccessEventDTO);

    /**
     * Updates a doorAccessEvent.
     *
     * @param doorAccessEventDTO the entity to update.
     * @return the persisted entity.
     */
    DoorAccessEventDTO update(DoorAccessEventDTO doorAccessEventDTO);

    /**
     * Partially updates a doorAccessEvent.
     *
     * @param doorAccessEventDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DoorAccessEventDTO> partialUpdate(DoorAccessEventDTO doorAccessEventDTO);

    /**
     * Get the "id" doorAccessEvent.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DoorAccessEventDTO> findOne(Long id);

    /**
     * Delete the "id" doorAccessEvent.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
