package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.UtilityCostRecordDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.UtilityCostRecord}.
 */
public interface UtilityCostRecordService {
    /**
     * Save a utilityCostRecord.
     *
     * @param utilityCostRecordDTO the entity to save.
     * @return the persisted entity.
     */
    UtilityCostRecordDTO save(UtilityCostRecordDTO utilityCostRecordDTO);

    /**
     * Updates a utilityCostRecord.
     *
     * @param utilityCostRecordDTO the entity to update.
     * @return the persisted entity.
     */
    UtilityCostRecordDTO update(UtilityCostRecordDTO utilityCostRecordDTO);

    /**
     * Partially updates a utilityCostRecord.
     *
     * @param utilityCostRecordDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<UtilityCostRecordDTO> partialUpdate(UtilityCostRecordDTO utilityCostRecordDTO);

    /**
     * Get all the utilityCostRecords with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<UtilityCostRecordDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" utilityCostRecord.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<UtilityCostRecordDTO> findOne(Long id);

    /**
     * Delete the "id" utilityCostRecord.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
