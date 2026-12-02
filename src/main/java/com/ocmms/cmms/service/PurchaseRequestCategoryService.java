package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.PurchaseRequestCategoryDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.PurchaseRequestCategory}.
 */
public interface PurchaseRequestCategoryService {
    /**
     * Save a purchaseRequestCategory.
     *
     * @param purchaseRequestCategoryDTO the entity to save.
     * @return the persisted entity.
     */
    PurchaseRequestCategoryDTO save(PurchaseRequestCategoryDTO purchaseRequestCategoryDTO);

    /**
     * Updates a purchaseRequestCategory.
     *
     * @param purchaseRequestCategoryDTO the entity to update.
     * @return the persisted entity.
     */
    PurchaseRequestCategoryDTO update(PurchaseRequestCategoryDTO purchaseRequestCategoryDTO);

    /**
     * Partially updates a purchaseRequestCategory.
     *
     * @param purchaseRequestCategoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PurchaseRequestCategoryDTO> partialUpdate(PurchaseRequestCategoryDTO purchaseRequestCategoryDTO);

    /**
     * Get the "id" purchaseRequestCategory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PurchaseRequestCategoryDTO> findOne(Long id);

    /**
     * Delete the "id" purchaseRequestCategory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
