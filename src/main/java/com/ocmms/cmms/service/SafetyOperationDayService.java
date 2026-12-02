package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.SafetyOperationDayDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.SafetyOperationDay}.
 */
public interface SafetyOperationDayService {
    /**
     * Save a safetyOperationDay.
     *
     * @param safetyOperationDayDTO the entity to save.
     * @return the persisted entity.
     */
    SafetyOperationDayDTO save(SafetyOperationDayDTO safetyOperationDayDTO);

    /**
     * Updates a safetyOperationDay.
     *
     * @param safetyOperationDayDTO the entity to update.
     * @return the persisted entity.
     */
    SafetyOperationDayDTO update(SafetyOperationDayDTO safetyOperationDayDTO);

    /**
     * Partially updates a safetyOperationDay.
     *
     * @param safetyOperationDayDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SafetyOperationDayDTO> partialUpdate(SafetyOperationDayDTO safetyOperationDayDTO);

    /**
     * Get the "id" safetyOperationDay.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SafetyOperationDayDTO> findOne(Long id);

    /**
     * Delete the "id" safetyOperationDay.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
