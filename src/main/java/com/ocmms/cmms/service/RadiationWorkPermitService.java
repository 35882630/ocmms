package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.RadiationWorkPermitDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.RadiationWorkPermit}.
 */
public interface RadiationWorkPermitService {
    /**
     * Save a radiationWorkPermit.
     *
     * @param radiationWorkPermitDTO the entity to save.
     * @return the persisted entity.
     */
    RadiationWorkPermitDTO save(RadiationWorkPermitDTO radiationWorkPermitDTO);

    /**
     * Updates a radiationWorkPermit.
     *
     * @param radiationWorkPermitDTO the entity to update.
     * @return the persisted entity.
     */
    RadiationWorkPermitDTO update(RadiationWorkPermitDTO radiationWorkPermitDTO);

    /**
     * Partially updates a radiationWorkPermit.
     *
     * @param radiationWorkPermitDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RadiationWorkPermitDTO> partialUpdate(RadiationWorkPermitDTO radiationWorkPermitDTO);

    /**
     * Get all the radiationWorkPermits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RadiationWorkPermitDTO> findAll(Pageable pageable);

    /**
     * Get all the radiationWorkPermits with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RadiationWorkPermitDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" radiationWorkPermit.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RadiationWorkPermitDTO> findOne(Long id);

    /**
     * Delete the "id" radiationWorkPermit.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
