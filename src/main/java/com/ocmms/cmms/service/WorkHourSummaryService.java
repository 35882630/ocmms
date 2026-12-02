package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WorkHourSummaryDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WorkHourSummary}.
 */
public interface WorkHourSummaryService {
    /**
     * Save a workHourSummary.
     *
     * @param workHourSummaryDTO the entity to save.
     * @return the persisted entity.
     */
    WorkHourSummaryDTO save(WorkHourSummaryDTO workHourSummaryDTO);

    /**
     * Updates a workHourSummary.
     *
     * @param workHourSummaryDTO the entity to update.
     * @return the persisted entity.
     */
    WorkHourSummaryDTO update(WorkHourSummaryDTO workHourSummaryDTO);

    /**
     * Partially updates a workHourSummary.
     *
     * @param workHourSummaryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WorkHourSummaryDTO> partialUpdate(WorkHourSummaryDTO workHourSummaryDTO);

    /**
     * Get all the workHourSummaries with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WorkHourSummaryDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" workHourSummary.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WorkHourSummaryDTO> findOne(Long id);

    /**
     * Delete the "id" workHourSummary.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
