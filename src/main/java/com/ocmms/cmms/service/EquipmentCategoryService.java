package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.EquipmentCategoryDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.EquipmentCategory}.
 */
public interface EquipmentCategoryService {
    /**
     * Save a equipmentCategory.
     *
     * @param equipmentCategoryDTO the entity to save.
     * @return the persisted entity.
     */
    EquipmentCategoryDTO save(EquipmentCategoryDTO equipmentCategoryDTO);

    /**
     * Updates a equipmentCategory.
     *
     * @param equipmentCategoryDTO the entity to update.
     * @return the persisted entity.
     */
    EquipmentCategoryDTO update(EquipmentCategoryDTO equipmentCategoryDTO);

    /**
     * Partially updates a equipmentCategory.
     *
     * @param equipmentCategoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<EquipmentCategoryDTO> partialUpdate(EquipmentCategoryDTO equipmentCategoryDTO);

    /**
     * Get the "id" equipmentCategory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<EquipmentCategoryDTO> findOne(Long id);

    /**
     * Delete the "id" equipmentCategory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
