package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProjectPlanDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProjectPlan}.
 */
public interface ProjectPlanService {
    /**
     * Save a projectPlan.
     *
     * @param projectPlanDTO the entity to save.
     * @return the persisted entity.
     */
    ProjectPlanDTO save(ProjectPlanDTO projectPlanDTO);

    /**
     * Updates a projectPlan.
     *
     * @param projectPlanDTO the entity to update.
     * @return the persisted entity.
     */
    ProjectPlanDTO update(ProjectPlanDTO projectPlanDTO);

    /**
     * Partially updates a projectPlan.
     *
     * @param projectPlanDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProjectPlanDTO> partialUpdate(ProjectPlanDTO projectPlanDTO);

    /**
     * Get all the projectPlans with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProjectPlanDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" projectPlan.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProjectPlanDTO> findOne(Long id);

    /**
     * Delete the "id" projectPlan.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
