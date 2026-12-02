package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WorkTaskPriorityDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WorkTaskPriority}.
 */
public interface WorkTaskPriorityService {
    /**
     * Save a workTaskPriority.
     *
     * @param workTaskPriorityDTO the entity to save.
     * @return the persisted entity.
     */
    WorkTaskPriorityDTO save(WorkTaskPriorityDTO workTaskPriorityDTO);

    /**
     * Updates a workTaskPriority.
     *
     * @param workTaskPriorityDTO the entity to update.
     * @return the persisted entity.
     */
    WorkTaskPriorityDTO update(WorkTaskPriorityDTO workTaskPriorityDTO);

    /**
     * Partially updates a workTaskPriority.
     *
     * @param workTaskPriorityDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WorkTaskPriorityDTO> partialUpdate(WorkTaskPriorityDTO workTaskPriorityDTO);

    /**
     * Get the "id" workTaskPriority.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WorkTaskPriorityDTO> findOne(Long id);

    /**
     * Delete the "id" workTaskPriority.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
