package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.MaterialInventory}.
 */
public interface MaterialInventoryService {
    /**
     * Save a materialInventory.
     *
     * @param materialInventoryDTO the entity to save.
     * @return the persisted entity.
     */
    MaterialInventoryDTO save(MaterialInventoryDTO materialInventoryDTO);

    /**
     * Updates a materialInventory.
     *
     * @param materialInventoryDTO the entity to update.
     * @return the persisted entity.
     */
    MaterialInventoryDTO update(MaterialInventoryDTO materialInventoryDTO);

    /**
     * Partially updates a materialInventory.
     *
     * @param materialInventoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MaterialInventoryDTO> partialUpdate(MaterialInventoryDTO materialInventoryDTO);

    /**
     * Get all the materialInventories with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<MaterialInventoryDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" materialInventory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MaterialInventoryDTO> findOne(Long id);

    /**
     * Delete the "id" materialInventory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
