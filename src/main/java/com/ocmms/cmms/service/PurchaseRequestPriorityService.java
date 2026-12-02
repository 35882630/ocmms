package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.PurchaseRequestPriorityDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.PurchaseRequestPriority}.
 */
public interface PurchaseRequestPriorityService {
    /**
     * Save a purchaseRequestPriority.
     *
     * @param purchaseRequestPriorityDTO the entity to save.
     * @return the persisted entity.
     */
    PurchaseRequestPriorityDTO save(PurchaseRequestPriorityDTO purchaseRequestPriorityDTO);

    /**
     * Updates a purchaseRequestPriority.
     *
     * @param purchaseRequestPriorityDTO the entity to update.
     * @return the persisted entity.
     */
    PurchaseRequestPriorityDTO update(PurchaseRequestPriorityDTO purchaseRequestPriorityDTO);

    /**
     * Partially updates a purchaseRequestPriority.
     *
     * @param purchaseRequestPriorityDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PurchaseRequestPriorityDTO> partialUpdate(PurchaseRequestPriorityDTO purchaseRequestPriorityDTO);

    /**
     * Get the "id" purchaseRequestPriority.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PurchaseRequestPriorityDTO> findOne(Long id);

    /**
     * Delete the "id" purchaseRequestPriority.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
