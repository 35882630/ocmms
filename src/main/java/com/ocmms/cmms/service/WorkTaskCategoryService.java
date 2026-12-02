package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WorkTaskCategoryDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WorkTaskCategory}.
 */
public interface WorkTaskCategoryService {
    /**
     * Save a workTaskCategory.
     *
     * @param workTaskCategoryDTO the entity to save.
     * @return the persisted entity.
     */
    WorkTaskCategoryDTO save(WorkTaskCategoryDTO workTaskCategoryDTO);

    /**
     * Updates a workTaskCategory.
     *
     * @param workTaskCategoryDTO the entity to update.
     * @return the persisted entity.
     */
    WorkTaskCategoryDTO update(WorkTaskCategoryDTO workTaskCategoryDTO);

    /**
     * Partially updates a workTaskCategory.
     *
     * @param workTaskCategoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WorkTaskCategoryDTO> partialUpdate(WorkTaskCategoryDTO workTaskCategoryDTO);

    /**
     * Get the "id" workTaskCategory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WorkTaskCategoryDTO> findOne(Long id);

    /**
     * Delete the "id" workTaskCategory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
