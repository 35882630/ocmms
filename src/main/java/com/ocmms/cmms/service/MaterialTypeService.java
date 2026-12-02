package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.MaterialTypeDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.MaterialType}.
 */
public interface MaterialTypeService {
    /**
     * Save a materialType.
     *
     * @param materialTypeDTO the entity to save.
     * @return the persisted entity.
     */
    MaterialTypeDTO save(MaterialTypeDTO materialTypeDTO);

    /**
     * Updates a materialType.
     *
     * @param materialTypeDTO the entity to update.
     * @return the persisted entity.
     */
    MaterialTypeDTO update(MaterialTypeDTO materialTypeDTO);

    /**
     * Partially updates a materialType.
     *
     * @param materialTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MaterialTypeDTO> partialUpdate(MaterialTypeDTO materialTypeDTO);

    /**
     * Get the "id" materialType.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MaterialTypeDTO> findOne(Long id);

    /**
     * Delete the "id" materialType.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
