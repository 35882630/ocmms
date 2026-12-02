package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ElectricityConsumptionDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ElectricityConsumption}.
 */
public interface ElectricityConsumptionService {
    /**
     * Save a electricityConsumption.
     *
     * @param electricityConsumptionDTO the entity to save.
     * @return the persisted entity.
     */
    ElectricityConsumptionDTO save(ElectricityConsumptionDTO electricityConsumptionDTO);

    /**
     * Updates a electricityConsumption.
     *
     * @param electricityConsumptionDTO the entity to update.
     * @return the persisted entity.
     */
    ElectricityConsumptionDTO update(ElectricityConsumptionDTO electricityConsumptionDTO);

    /**
     * Partially updates a electricityConsumption.
     *
     * @param electricityConsumptionDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ElectricityConsumptionDTO> partialUpdate(ElectricityConsumptionDTO electricityConsumptionDTO);

    /**
     * Get all the electricityConsumptions with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ElectricityConsumptionDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" electricityConsumption.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ElectricityConsumptionDTO> findOne(Long id);

    /**
     * Delete the "id" electricityConsumption.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
