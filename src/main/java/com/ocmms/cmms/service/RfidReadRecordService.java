package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.RfidReadRecordDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.RfidReadRecord}.
 */
public interface RfidReadRecordService {
    /**
     * Save a rfidReadRecord.
     *
     * @param rfidReadRecordDTO the entity to save.
     * @return the persisted entity.
     */
    RfidReadRecordDTO save(RfidReadRecordDTO rfidReadRecordDTO);

    /**
     * Updates a rfidReadRecord.
     *
     * @param rfidReadRecordDTO the entity to update.
     * @return the persisted entity.
     */
    RfidReadRecordDTO update(RfidReadRecordDTO rfidReadRecordDTO);

    /**
     * Partially updates a rfidReadRecord.
     *
     * @param rfidReadRecordDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RfidReadRecordDTO> partialUpdate(RfidReadRecordDTO rfidReadRecordDTO);

    /**
     * Get all the rfidReadRecords with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RfidReadRecordDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" rfidReadRecord.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RfidReadRecordDTO> findOne(Long id);

    /**
     * Delete the "id" rfidReadRecord.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
