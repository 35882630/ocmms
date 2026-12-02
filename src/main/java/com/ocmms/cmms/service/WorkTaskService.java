package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WorkTaskDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WorkTask}.
 */
public interface WorkTaskService {
    /**
     * Save a workTask.
     *
     * @param workTaskDTO the entity to save.
     * @return the persisted entity.
     */
    WorkTaskDTO save(WorkTaskDTO workTaskDTO);

    /**
     * Updates a workTask.
     *
     * @param workTaskDTO the entity to update.
     * @return the persisted entity.
     */
    WorkTaskDTO update(WorkTaskDTO workTaskDTO);

    /**
     * Partially updates a workTask.
     *
     * @param workTaskDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WorkTaskDTO> partialUpdate(WorkTaskDTO workTaskDTO);

    /**
     * Get all the workTasks with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WorkTaskDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" workTask.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WorkTaskDTO> findOne(Long id);

    /**
     * Delete the "id" workTask.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
