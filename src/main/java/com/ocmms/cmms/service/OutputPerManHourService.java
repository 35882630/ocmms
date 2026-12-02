package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.OutputPerManHourDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.OutputPerManHour}.
 */
public interface OutputPerManHourService {
    /**
     * Save a outputPerManHour.
     *
     * @param outputPerManHourDTO the entity to save.
     * @return the persisted entity.
     */
    OutputPerManHourDTO save(OutputPerManHourDTO outputPerManHourDTO);

    /**
     * Updates a outputPerManHour.
     *
     * @param outputPerManHourDTO the entity to update.
     * @return the persisted entity.
     */
    OutputPerManHourDTO update(OutputPerManHourDTO outputPerManHourDTO);

    /**
     * Partially updates a outputPerManHour.
     *
     * @param outputPerManHourDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<OutputPerManHourDTO> partialUpdate(OutputPerManHourDTO outputPerManHourDTO);

    /**
     * Get all the outputPerManHours with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<OutputPerManHourDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" outputPerManHour.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<OutputPerManHourDTO> findOne(Long id);

    /**
     * Delete the "id" outputPerManHour.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
