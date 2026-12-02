package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WorkShiftDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WorkShift}.
 */
public interface WorkShiftService {
    /**
     * Save a workShift.
     *
     * @param workShiftDTO the entity to save.
     * @return the persisted entity.
     */
    WorkShiftDTO save(WorkShiftDTO workShiftDTO);

    /**
     * Updates a workShift.
     *
     * @param workShiftDTO the entity to update.
     * @return the persisted entity.
     */
    WorkShiftDTO update(WorkShiftDTO workShiftDTO);

    /**
     * Partially updates a workShift.
     *
     * @param workShiftDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WorkShiftDTO> partialUpdate(WorkShiftDTO workShiftDTO);

    /**
     * Get the "id" workShift.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WorkShiftDTO> findOne(Long id);

    /**
     * Delete the "id" workShift.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
