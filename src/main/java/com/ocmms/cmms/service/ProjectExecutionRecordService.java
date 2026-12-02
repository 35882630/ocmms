package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProjectExecutionRecordDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProjectExecutionRecord}.
 */
public interface ProjectExecutionRecordService {
    /**
     * Save a projectExecutionRecord.
     *
     * @param projectExecutionRecordDTO the entity to save.
     * @return the persisted entity.
     */
    ProjectExecutionRecordDTO save(ProjectExecutionRecordDTO projectExecutionRecordDTO);

    /**
     * Updates a projectExecutionRecord.
     *
     * @param projectExecutionRecordDTO the entity to update.
     * @return the persisted entity.
     */
    ProjectExecutionRecordDTO update(ProjectExecutionRecordDTO projectExecutionRecordDTO);

    /**
     * Partially updates a projectExecutionRecord.
     *
     * @param projectExecutionRecordDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProjectExecutionRecordDTO> partialUpdate(ProjectExecutionRecordDTO projectExecutionRecordDTO);

    /**
     * Get all the projectExecutionRecords with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProjectExecutionRecordDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" projectExecutionRecord.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProjectExecutionRecordDTO> findOne(Long id);

    /**
     * Delete the "id" projectExecutionRecord.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
