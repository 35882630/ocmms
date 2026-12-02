package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.MaterialCategoryDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.MaterialCategory}.
 */
public interface MaterialCategoryService {
    /**
     * Save a materialCategory.
     *
     * @param materialCategoryDTO the entity to save.
     * @return the persisted entity.
     */
    MaterialCategoryDTO save(MaterialCategoryDTO materialCategoryDTO);

    /**
     * Updates a materialCategory.
     *
     * @param materialCategoryDTO the entity to update.
     * @return the persisted entity.
     */
    MaterialCategoryDTO update(MaterialCategoryDTO materialCategoryDTO);

    /**
     * Partially updates a materialCategory.
     *
     * @param materialCategoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MaterialCategoryDTO> partialUpdate(MaterialCategoryDTO materialCategoryDTO);

    /**
     * Get the "id" materialCategory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MaterialCategoryDTO> findOne(Long id);

    /**
     * Delete the "id" materialCategory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
