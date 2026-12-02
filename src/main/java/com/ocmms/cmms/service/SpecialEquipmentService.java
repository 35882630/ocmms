package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.SpecialEquipmentDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.SpecialEquipment}.
 */
public interface SpecialEquipmentService {
    /**
     * Save a specialEquipment.
     *
     * @param specialEquipmentDTO the entity to save.
     * @return the persisted entity.
     */
    SpecialEquipmentDTO save(SpecialEquipmentDTO specialEquipmentDTO);

    /**
     * Updates a specialEquipment.
     *
     * @param specialEquipmentDTO the entity to update.
     * @return the persisted entity.
     */
    SpecialEquipmentDTO update(SpecialEquipmentDTO specialEquipmentDTO);

    /**
     * Partially updates a specialEquipment.
     *
     * @param specialEquipmentDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SpecialEquipmentDTO> partialUpdate(SpecialEquipmentDTO specialEquipmentDTO);

    /**
     * Get the "id" specialEquipment.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SpecialEquipmentDTO> findOne(Long id);

    /**
     * Delete the "id" specialEquipment.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
