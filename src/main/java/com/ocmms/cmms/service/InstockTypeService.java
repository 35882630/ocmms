package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.InstockTypeDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.InstockType}.
 */
public interface InstockTypeService {
    /**
     * Save a instockType.
     *
     * @param instockTypeDTO the entity to save.
     * @return the persisted entity.
     */
    InstockTypeDTO save(InstockTypeDTO instockTypeDTO);

    /**
     * Updates a instockType.
     *
     * @param instockTypeDTO the entity to update.
     * @return the persisted entity.
     */
    InstockTypeDTO update(InstockTypeDTO instockTypeDTO);

    /**
     * Partially updates a instockType.
     *
     * @param instockTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<InstockTypeDTO> partialUpdate(InstockTypeDTO instockTypeDTO);

    /**
     * Get the "id" instockType.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<InstockTypeDTO> findOne(Long id);

    /**
     * Delete the "id" instockType.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
