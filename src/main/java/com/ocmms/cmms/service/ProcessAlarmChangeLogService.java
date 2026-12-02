package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProcessAlarmChangeLogDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProcessAlarmChangeLog}.
 */
public interface ProcessAlarmChangeLogService {
    /**
     * Save a processAlarmChangeLog.
     *
     * @param processAlarmChangeLogDTO the entity to save.
     * @return the persisted entity.
     */
    ProcessAlarmChangeLogDTO save(ProcessAlarmChangeLogDTO processAlarmChangeLogDTO);

    /**
     * Updates a processAlarmChangeLog.
     *
     * @param processAlarmChangeLogDTO the entity to update.
     * @return the persisted entity.
     */
    ProcessAlarmChangeLogDTO update(ProcessAlarmChangeLogDTO processAlarmChangeLogDTO);

    /**
     * Partially updates a processAlarmChangeLog.
     *
     * @param processAlarmChangeLogDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProcessAlarmChangeLogDTO> partialUpdate(ProcessAlarmChangeLogDTO processAlarmChangeLogDTO);

    /**
     * Get all the processAlarmChangeLogs with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProcessAlarmChangeLogDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" processAlarmChangeLog.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProcessAlarmChangeLogDTO> findOne(Long id);

    /**
     * Delete the "id" processAlarmChangeLog.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
