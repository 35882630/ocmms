package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProductionRecordDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProductionRecord}.
 */
public interface ProductionRecordService {
    /**
     * Save a productionRecord.
     *
     * @param productionRecordDTO the entity to save.
     * @return the persisted entity.
     */
    ProductionRecordDTO save(ProductionRecordDTO productionRecordDTO);

    /**
     * Updates a productionRecord.
     *
     * @param productionRecordDTO the entity to update.
     * @return the persisted entity.
     */
    ProductionRecordDTO update(ProductionRecordDTO productionRecordDTO);

    /**
     * Partially updates a productionRecord.
     *
     * @param productionRecordDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProductionRecordDTO> partialUpdate(ProductionRecordDTO productionRecordDTO);

    /**
     * Get all the productionRecords with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProductionRecordDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" productionRecord.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProductionRecordDTO> findOne(Long id);

    /**
     * Delete the "id" productionRecord.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
