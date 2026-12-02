package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ObservationHazardousDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ObservationHazardous}.
 */
public interface ObservationHazardousService {
    /**
     * Save a observationHazardous.
     *
     * @param observationHazardousDTO the entity to save.
     * @return the persisted entity.
     */
    ObservationHazardousDTO save(ObservationHazardousDTO observationHazardousDTO);

    /**
     * Updates a observationHazardous.
     *
     * @param observationHazardousDTO the entity to update.
     * @return the persisted entity.
     */
    ObservationHazardousDTO update(ObservationHazardousDTO observationHazardousDTO);

    /**
     * Partially updates a observationHazardous.
     *
     * @param observationHazardousDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ObservationHazardousDTO> partialUpdate(ObservationHazardousDTO observationHazardousDTO);

    /**
     * Get all the observationHazardouses with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ObservationHazardousDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" observationHazardous.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ObservationHazardousDTO> findOne(Long id);

    /**
     * Delete the "id" observationHazardous.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
