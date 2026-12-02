package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.IncidentCategoryDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.IncidentCategory}.
 */
public interface IncidentCategoryService {
    /**
     * Save a incidentCategory.
     *
     * @param incidentCategoryDTO the entity to save.
     * @return the persisted entity.
     */
    IncidentCategoryDTO save(IncidentCategoryDTO incidentCategoryDTO);

    /**
     * Updates a incidentCategory.
     *
     * @param incidentCategoryDTO the entity to update.
     * @return the persisted entity.
     */
    IncidentCategoryDTO update(IncidentCategoryDTO incidentCategoryDTO);

    /**
     * Partially updates a incidentCategory.
     *
     * @param incidentCategoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<IncidentCategoryDTO> partialUpdate(IncidentCategoryDTO incidentCategoryDTO);

    /**
     * Get the "id" incidentCategory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<IncidentCategoryDTO> findOne(Long id);

    /**
     * Delete the "id" incidentCategory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
