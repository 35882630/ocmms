package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProjectCostRecordDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProjectCostRecord}.
 */
public interface ProjectCostRecordService {
    /**
     * Save a projectCostRecord.
     *
     * @param projectCostRecordDTO the entity to save.
     * @return the persisted entity.
     */
    ProjectCostRecordDTO save(ProjectCostRecordDTO projectCostRecordDTO);

    /**
     * Updates a projectCostRecord.
     *
     * @param projectCostRecordDTO the entity to update.
     * @return the persisted entity.
     */
    ProjectCostRecordDTO update(ProjectCostRecordDTO projectCostRecordDTO);

    /**
     * Partially updates a projectCostRecord.
     *
     * @param projectCostRecordDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProjectCostRecordDTO> partialUpdate(ProjectCostRecordDTO projectCostRecordDTO);

    /**
     * Get all the projectCostRecords with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProjectCostRecordDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" projectCostRecord.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProjectCostRecordDTO> findOne(Long id);

    /**
     * Delete the "id" projectCostRecord.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
