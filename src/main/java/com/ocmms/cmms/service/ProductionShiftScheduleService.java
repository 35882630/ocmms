package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProductionShiftScheduleDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProductionShiftSchedule}.
 */
public interface ProductionShiftScheduleService {
    /**
     * Save a productionShiftSchedule.
     *
     * @param productionShiftScheduleDTO the entity to save.
     * @return the persisted entity.
     */
    ProductionShiftScheduleDTO save(ProductionShiftScheduleDTO productionShiftScheduleDTO);

    /**
     * Updates a productionShiftSchedule.
     *
     * @param productionShiftScheduleDTO the entity to update.
     * @return the persisted entity.
     */
    ProductionShiftScheduleDTO update(ProductionShiftScheduleDTO productionShiftScheduleDTO);

    /**
     * Partially updates a productionShiftSchedule.
     *
     * @param productionShiftScheduleDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProductionShiftScheduleDTO> partialUpdate(ProductionShiftScheduleDTO productionShiftScheduleDTO);

    /**
     * Get all the productionShiftSchedules with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProductionShiftScheduleDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" productionShiftSchedule.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProductionShiftScheduleDTO> findOne(Long id);

    /**
     * Delete the "id" productionShiftSchedule.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
