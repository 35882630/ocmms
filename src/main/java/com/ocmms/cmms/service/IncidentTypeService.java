package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.IncidentTypeDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.IncidentType}.
 */
public interface IncidentTypeService {
    /**
     * Save a incidentType.
     *
     * @param incidentTypeDTO the entity to save.
     * @return the persisted entity.
     */
    IncidentTypeDTO save(IncidentTypeDTO incidentTypeDTO);

    /**
     * Updates a incidentType.
     *
     * @param incidentTypeDTO the entity to update.
     * @return the persisted entity.
     */
    IncidentTypeDTO update(IncidentTypeDTO incidentTypeDTO);

    /**
     * Partially updates a incidentType.
     *
     * @param incidentTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<IncidentTypeDTO> partialUpdate(IncidentTypeDTO incidentTypeDTO);

    /**
     * Get the "id" incidentType.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<IncidentTypeDTO> findOne(Long id);

    /**
     * Delete the "id" incidentType.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
