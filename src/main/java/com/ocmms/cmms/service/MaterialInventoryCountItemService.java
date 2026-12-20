package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.MaterialInventoryCountItemDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.MaterialInventoryCountItem}.
 */
public interface MaterialInventoryCountItemService {
    /**
     * Save a materialInventoryCountItem.
     *
     * @param materialInventoryCountItemDTO the entity to save.
     * @return the persisted entity.
     */
    MaterialInventoryCountItemDTO save(MaterialInventoryCountItemDTO materialInventoryCountItemDTO);

    /**
     * Updates a materialInventoryCountItem.
     *
     * @param materialInventoryCountItemDTO the entity to update.
     * @return the persisted entity.
     */
    MaterialInventoryCountItemDTO update(MaterialInventoryCountItemDTO materialInventoryCountItemDTO);

    /**
     * Partially updates a materialInventoryCountItem.
     *
     * @param materialInventoryCountItemDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MaterialInventoryCountItemDTO> partialUpdate(MaterialInventoryCountItemDTO materialInventoryCountItemDTO);

    /**
     * Get all the materialInventoryCountItems with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<MaterialInventoryCountItemDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" materialInventoryCountItem.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MaterialInventoryCountItemDTO> findOne(Long id);

    /**
     * Delete the "id" materialInventoryCountItem.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
