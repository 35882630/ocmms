package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.AttendanceRecordDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.AttendanceRecord}.
 */
public interface AttendanceRecordService {
    /**
     * Save a attendanceRecord.
     *
     * @param attendanceRecordDTO the entity to save.
     * @return the persisted entity.
     */
    AttendanceRecordDTO save(AttendanceRecordDTO attendanceRecordDTO);

    /**
     * Updates a attendanceRecord.
     *
     * @param attendanceRecordDTO the entity to update.
     * @return the persisted entity.
     */
    AttendanceRecordDTO update(AttendanceRecordDTO attendanceRecordDTO);

    /**
     * Partially updates a attendanceRecord.
     *
     * @param attendanceRecordDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AttendanceRecordDTO> partialUpdate(AttendanceRecordDTO attendanceRecordDTO);

    /**
     * Get all the attendanceRecords with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<AttendanceRecordDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" attendanceRecord.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AttendanceRecordDTO> findOne(Long id);

    /**
     * Delete the "id" attendanceRecord.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
