package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.UtilityMeterDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.UtilityMeter}.
 */
public interface UtilityMeterService {
    /**
     * Save a utilityMeter.
     *
     * @param utilityMeterDTO the entity to save.
     * @return the persisted entity.
     */
    UtilityMeterDTO save(UtilityMeterDTO utilityMeterDTO);

    /**
     * Updates a utilityMeter.
     *
     * @param utilityMeterDTO the entity to update.
     * @return the persisted entity.
     */
    UtilityMeterDTO update(UtilityMeterDTO utilityMeterDTO);

    /**
     * Partially updates a utilityMeter.
     *
     * @param utilityMeterDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<UtilityMeterDTO> partialUpdate(UtilityMeterDTO utilityMeterDTO);

    /**
     * Get all the utilityMeters with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<UtilityMeterDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" utilityMeter.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<UtilityMeterDTO> findOne(Long id);

    /**
     * Delete the "id" utilityMeter.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
