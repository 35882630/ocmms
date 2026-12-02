package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.AbcIndicatorDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.AbcIndicator}.
 */
public interface AbcIndicatorService {
    /**
     * Save a abcIndicator.
     *
     * @param abcIndicatorDTO the entity to save.
     * @return the persisted entity.
     */
    AbcIndicatorDTO save(AbcIndicatorDTO abcIndicatorDTO);

    /**
     * Updates a abcIndicator.
     *
     * @param abcIndicatorDTO the entity to update.
     * @return the persisted entity.
     */
    AbcIndicatorDTO update(AbcIndicatorDTO abcIndicatorDTO);

    /**
     * Partially updates a abcIndicator.
     *
     * @param abcIndicatorDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AbcIndicatorDTO> partialUpdate(AbcIndicatorDTO abcIndicatorDTO);

    /**
     * Get the "id" abcIndicator.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AbcIndicatorDTO> findOne(Long id);

    /**
     * Delete the "id" abcIndicator.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
