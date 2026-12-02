package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ObservationStatusDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ObservationStatus}.
 */
public interface ObservationStatusService {
    /**
     * Save a observationStatus.
     *
     * @param observationStatusDTO the entity to save.
     * @return the persisted entity.
     */
    ObservationStatusDTO save(ObservationStatusDTO observationStatusDTO);

    /**
     * Updates a observationStatus.
     *
     * @param observationStatusDTO the entity to update.
     * @return the persisted entity.
     */
    ObservationStatusDTO update(ObservationStatusDTO observationStatusDTO);

    /**
     * Partially updates a observationStatus.
     *
     * @param observationStatusDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ObservationStatusDTO> partialUpdate(ObservationStatusDTO observationStatusDTO);

    /**
     * Get the "id" observationStatus.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ObservationStatusDTO> findOne(Long id);

    /**
     * Delete the "id" observationStatus.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
