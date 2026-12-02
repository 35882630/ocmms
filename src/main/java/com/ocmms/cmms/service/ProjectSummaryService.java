package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProjectSummaryDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProjectSummary}.
 */
public interface ProjectSummaryService {
    /**
     * Save a projectSummary.
     *
     * @param projectSummaryDTO the entity to save.
     * @return the persisted entity.
     */
    ProjectSummaryDTO save(ProjectSummaryDTO projectSummaryDTO);

    /**
     * Updates a projectSummary.
     *
     * @param projectSummaryDTO the entity to update.
     * @return the persisted entity.
     */
    ProjectSummaryDTO update(ProjectSummaryDTO projectSummaryDTO);

    /**
     * Partially updates a projectSummary.
     *
     * @param projectSummaryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProjectSummaryDTO> partialUpdate(ProjectSummaryDTO projectSummaryDTO);

    /**
     * Get all the projectSummaries with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProjectSummaryDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" projectSummary.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProjectSummaryDTO> findOne(Long id);

    /**
     * Delete the "id" projectSummary.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
