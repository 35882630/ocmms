package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.MaterialInstockDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.MaterialInstock}.
 */
public interface MaterialInstockService {
    /**
     * Save a materialInstock.
     *
     * @param materialInstockDTO the entity to save.
     * @return the persisted entity.
     */
    MaterialInstockDTO save(MaterialInstockDTO materialInstockDTO);

    /**
     * Updates a materialInstock.
     *
     * @param materialInstockDTO the entity to update.
     * @return the persisted entity.
     */
    MaterialInstockDTO update(MaterialInstockDTO materialInstockDTO);

    /**
     * Partially updates a materialInstock.
     *
     * @param materialInstockDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MaterialInstockDTO> partialUpdate(MaterialInstockDTO materialInstockDTO);

    /**
     * Get all the materialInstocks with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<MaterialInstockDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" materialInstock.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MaterialInstockDTO> findOne(Long id);

    /**
     * Delete the "id" materialInstock.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
