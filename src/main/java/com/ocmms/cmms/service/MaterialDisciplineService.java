package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.MaterialDisciplineDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.MaterialDiscipline}.
 */
public interface MaterialDisciplineService {
    /**
     * Save a materialDiscipline.
     *
     * @param materialDisciplineDTO the entity to save.
     * @return the persisted entity.
     */
    MaterialDisciplineDTO save(MaterialDisciplineDTO materialDisciplineDTO);

    /**
     * Updates a materialDiscipline.
     *
     * @param materialDisciplineDTO the entity to update.
     * @return the persisted entity.
     */
    MaterialDisciplineDTO update(MaterialDisciplineDTO materialDisciplineDTO);

    /**
     * Partially updates a materialDiscipline.
     *
     * @param materialDisciplineDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MaterialDisciplineDTO> partialUpdate(MaterialDisciplineDTO materialDisciplineDTO);

    /**
     * Get the "id" materialDiscipline.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MaterialDisciplineDTO> findOne(Long id);

    /**
     * Delete the "id" materialDiscipline.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
