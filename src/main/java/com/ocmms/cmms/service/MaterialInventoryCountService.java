package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.MaterialInventoryCountDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.MaterialInventoryCount}.
 */
public interface MaterialInventoryCountService {
    /**
     * Save a materialInventoryCount.
     *
     * @param materialInventoryCountDTO the entity to save.
     * @return the persisted entity.
     */
    MaterialInventoryCountDTO save(MaterialInventoryCountDTO materialInventoryCountDTO);

    /**
     * Updates a materialInventoryCount.
     *
     * @param materialInventoryCountDTO the entity to update.
     * @return the persisted entity.
     */
    MaterialInventoryCountDTO update(MaterialInventoryCountDTO materialInventoryCountDTO);

    /**
     * Partially updates a materialInventoryCount.
     *
     * @param materialInventoryCountDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MaterialInventoryCountDTO> partialUpdate(MaterialInventoryCountDTO materialInventoryCountDTO);

    /**
     * Get all the materialInventoryCounts with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<MaterialInventoryCountDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" materialInventoryCount.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MaterialInventoryCountDTO> findOne(Long id);

    /**
     * Delete the "id" materialInventoryCount.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
