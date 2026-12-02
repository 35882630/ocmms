package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.PpeTypeDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.PpeType}.
 */
public interface PpeTypeService {
    /**
     * Save a ppeType.
     *
     * @param ppeTypeDTO the entity to save.
     * @return the persisted entity.
     */
    PpeTypeDTO save(PpeTypeDTO ppeTypeDTO);

    /**
     * Updates a ppeType.
     *
     * @param ppeTypeDTO the entity to update.
     * @return the persisted entity.
     */
    PpeTypeDTO update(PpeTypeDTO ppeTypeDTO);

    /**
     * Partially updates a ppeType.
     *
     * @param ppeTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PpeTypeDTO> partialUpdate(PpeTypeDTO ppeTypeDTO);

    /**
     * Get the "id" ppeType.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PpeTypeDTO> findOne(Long id);

    /**
     * Delete the "id" ppeType.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
