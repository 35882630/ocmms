package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.EquipmentTypeDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.EquipmentType}.
 */
public interface EquipmentTypeService {
    /**
     * Save a equipmentType.
     *
     * @param equipmentTypeDTO the entity to save.
     * @return the persisted entity.
     */
    EquipmentTypeDTO save(EquipmentTypeDTO equipmentTypeDTO);

    /**
     * Updates a equipmentType.
     *
     * @param equipmentTypeDTO the entity to update.
     * @return the persisted entity.
     */
    EquipmentTypeDTO update(EquipmentTypeDTO equipmentTypeDTO);

    /**
     * Partially updates a equipmentType.
     *
     * @param equipmentTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<EquipmentTypeDTO> partialUpdate(EquipmentTypeDTO equipmentTypeDTO);

    /**
     * Get all the equipmentTypes with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<EquipmentTypeDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" equipmentType.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<EquipmentTypeDTO> findOne(Long id);

    /**
     * Delete the "id" equipmentType.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
