package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.MaterialOutstockDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.MaterialOutstock}.
 */
public interface MaterialOutstockService {
    /**
     * Save a materialOutstock.
     *
     * @param materialOutstockDTO the entity to save.
     * @return the persisted entity.
     */
    MaterialOutstockDTO save(MaterialOutstockDTO materialOutstockDTO);

    /**
     * Updates a materialOutstock.
     *
     * @param materialOutstockDTO the entity to update.
     * @return the persisted entity.
     */
    MaterialOutstockDTO update(MaterialOutstockDTO materialOutstockDTO);

    /**
     * Partially updates a materialOutstock.
     *
     * @param materialOutstockDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MaterialOutstockDTO> partialUpdate(MaterialOutstockDTO materialOutstockDTO);

    /**
     * Get all the materialOutstocks with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<MaterialOutstockDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" materialOutstock.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MaterialOutstockDTO> findOne(Long id);

    /**
     * Delete the "id" materialOutstock.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
