package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.AlarmPriorityDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.AlarmPriority}.
 */
public interface AlarmPriorityService {
    /**
     * Save a alarmPriority.
     *
     * @param alarmPriorityDTO the entity to save.
     * @return the persisted entity.
     */
    AlarmPriorityDTO save(AlarmPriorityDTO alarmPriorityDTO);

    /**
     * Updates a alarmPriority.
     *
     * @param alarmPriorityDTO the entity to update.
     * @return the persisted entity.
     */
    AlarmPriorityDTO update(AlarmPriorityDTO alarmPriorityDTO);

    /**
     * Partially updates a alarmPriority.
     *
     * @param alarmPriorityDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AlarmPriorityDTO> partialUpdate(AlarmPriorityDTO alarmPriorityDTO);

    /**
     * Get the "id" alarmPriority.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AlarmPriorityDTO> findOne(Long id);

    /**
     * Delete the "id" alarmPriority.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
