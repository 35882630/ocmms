package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.UnitOfMeasure}.
 */
public interface UnitOfMeasureService {
    /**
     * Save a unitOfMeasure.
     *
     * @param unitOfMeasureDTO the entity to save.
     * @return the persisted entity.
     */
    UnitOfMeasureDTO save(UnitOfMeasureDTO unitOfMeasureDTO);

    /**
     * Updates a unitOfMeasure.
     *
     * @param unitOfMeasureDTO the entity to update.
     * @return the persisted entity.
     */
    UnitOfMeasureDTO update(UnitOfMeasureDTO unitOfMeasureDTO);

    /**
     * Partially updates a unitOfMeasure.
     *
     * @param unitOfMeasureDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<UnitOfMeasureDTO> partialUpdate(UnitOfMeasureDTO unitOfMeasureDTO);

    /**
     * Get the "id" unitOfMeasure.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<UnitOfMeasureDTO> findOne(Long id);

    /**
     * Delete the "id" unitOfMeasure.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
