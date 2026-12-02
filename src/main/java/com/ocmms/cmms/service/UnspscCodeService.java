package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.UnspscCodeDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.UnspscCode}.
 */
public interface UnspscCodeService {
    /**
     * Save a unspscCode.
     *
     * @param unspscCodeDTO the entity to save.
     * @return the persisted entity.
     */
    UnspscCodeDTO save(UnspscCodeDTO unspscCodeDTO);

    /**
     * Updates a unspscCode.
     *
     * @param unspscCodeDTO the entity to update.
     * @return the persisted entity.
     */
    UnspscCodeDTO update(UnspscCodeDTO unspscCodeDTO);

    /**
     * Partially updates a unspscCode.
     *
     * @param unspscCodeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<UnspscCodeDTO> partialUpdate(UnspscCodeDTO unspscCodeDTO);

    /**
     * Get the "id" unspscCode.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<UnspscCodeDTO> findOne(Long id);

    /**
     * Delete the "id" unspscCode.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
