package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.EquipmentStatusDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.EquipmentStatus}.
 */
public interface EquipmentStatusService {
    /**
     * Save a equipmentStatus.
     *
     * @param equipmentStatusDTO the entity to save.
     * @return the persisted entity.
     */
    EquipmentStatusDTO save(EquipmentStatusDTO equipmentStatusDTO);

    /**
     * Updates a equipmentStatus.
     *
     * @param equipmentStatusDTO the entity to update.
     * @return the persisted entity.
     */
    EquipmentStatusDTO update(EquipmentStatusDTO equipmentStatusDTO);

    /**
     * Partially updates a equipmentStatus.
     *
     * @param equipmentStatusDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<EquipmentStatusDTO> partialUpdate(EquipmentStatusDTO equipmentStatusDTO);

    /**
     * Get the "id" equipmentStatus.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<EquipmentStatusDTO> findOne(Long id);

    /**
     * Delete the "id" equipmentStatus.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
