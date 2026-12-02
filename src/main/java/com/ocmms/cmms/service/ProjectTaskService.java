package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProjectTaskDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProjectTask}.
 */
public interface ProjectTaskService {
    /**
     * Save a projectTask.
     *
     * @param projectTaskDTO the entity to save.
     * @return the persisted entity.
     */
    ProjectTaskDTO save(ProjectTaskDTO projectTaskDTO);

    /**
     * Updates a projectTask.
     *
     * @param projectTaskDTO the entity to update.
     * @return the persisted entity.
     */
    ProjectTaskDTO update(ProjectTaskDTO projectTaskDTO);

    /**
     * Partially updates a projectTask.
     *
     * @param projectTaskDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProjectTaskDTO> partialUpdate(ProjectTaskDTO projectTaskDTO);

    /**
     * Get all the projectTasks with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProjectTaskDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" projectTask.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProjectTaskDTO> findOne(Long id);

    /**
     * Delete the "id" projectTask.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
