package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WaterConsumptionDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WaterConsumption}.
 */
public interface WaterConsumptionService {
    /**
     * Save a waterConsumption.
     *
     * @param waterConsumptionDTO the entity to save.
     * @return the persisted entity.
     */
    WaterConsumptionDTO save(WaterConsumptionDTO waterConsumptionDTO);

    /**
     * Updates a waterConsumption.
     *
     * @param waterConsumptionDTO the entity to update.
     * @return the persisted entity.
     */
    WaterConsumptionDTO update(WaterConsumptionDTO waterConsumptionDTO);

    /**
     * Partially updates a waterConsumption.
     *
     * @param waterConsumptionDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WaterConsumptionDTO> partialUpdate(WaterConsumptionDTO waterConsumptionDTO);

    /**
     * Get all the waterConsumptions with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WaterConsumptionDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" waterConsumption.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WaterConsumptionDTO> findOne(Long id);

    /**
     * Delete the "id" waterConsumption.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
