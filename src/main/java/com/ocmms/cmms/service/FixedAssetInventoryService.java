package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.FixedAssetInventoryDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.FixedAssetInventory}.
 */
public interface FixedAssetInventoryService {
    /**
     * Save a fixedAssetInventory.
     *
     * @param fixedAssetInventoryDTO the entity to save.
     * @return the persisted entity.
     */
    FixedAssetInventoryDTO save(FixedAssetInventoryDTO fixedAssetInventoryDTO);

    /**
     * Updates a fixedAssetInventory.
     *
     * @param fixedAssetInventoryDTO the entity to update.
     * @return the persisted entity.
     */
    FixedAssetInventoryDTO update(FixedAssetInventoryDTO fixedAssetInventoryDTO);

    /**
     * Partially updates a fixedAssetInventory.
     *
     * @param fixedAssetInventoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<FixedAssetInventoryDTO> partialUpdate(FixedAssetInventoryDTO fixedAssetInventoryDTO);

    /**
     * Get all the fixedAssetInventories with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<FixedAssetInventoryDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" fixedAssetInventory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<FixedAssetInventoryDTO> findOne(Long id);

    /**
     * Delete the "id" fixedAssetInventory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
