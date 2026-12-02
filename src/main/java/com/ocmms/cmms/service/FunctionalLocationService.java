package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.FunctionalLocation}.
 */
public interface FunctionalLocationService {
    /**
     * Save a functionalLocation.
     *
     * @param functionalLocationDTO the entity to save.
     * @return the persisted entity.
     */
    FunctionalLocationDTO save(FunctionalLocationDTO functionalLocationDTO);

    /**
     * Updates a functionalLocation.
     *
     * @param functionalLocationDTO the entity to update.
     * @return the persisted entity.
     */
    FunctionalLocationDTO update(FunctionalLocationDTO functionalLocationDTO);

    /**
     * Partially updates a functionalLocation.
     *
     * @param functionalLocationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<FunctionalLocationDTO> partialUpdate(FunctionalLocationDTO functionalLocationDTO);

    /**
     * Get all the functionalLocations with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<FunctionalLocationDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" functionalLocation.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<FunctionalLocationDTO> findOne(Long id);

    /**
     * Delete the "id" functionalLocation.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
