package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.IncidentSeverityDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.IncidentSeverity}.
 */
public interface IncidentSeverityService {
    /**
     * Save a incidentSeverity.
     *
     * @param incidentSeverityDTO the entity to save.
     * @return the persisted entity.
     */
    IncidentSeverityDTO save(IncidentSeverityDTO incidentSeverityDTO);

    /**
     * Updates a incidentSeverity.
     *
     * @param incidentSeverityDTO the entity to update.
     * @return the persisted entity.
     */
    IncidentSeverityDTO update(IncidentSeverityDTO incidentSeverityDTO);

    /**
     * Partially updates a incidentSeverity.
     *
     * @param incidentSeverityDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<IncidentSeverityDTO> partialUpdate(IncidentSeverityDTO incidentSeverityDTO);

    /**
     * Get the "id" incidentSeverity.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<IncidentSeverityDTO> findOne(Long id);

    /**
     * Delete the "id" incidentSeverity.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
