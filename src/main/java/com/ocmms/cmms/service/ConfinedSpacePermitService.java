package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ConfinedSpacePermitDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ConfinedSpacePermit}.
 */
public interface ConfinedSpacePermitService {
    /**
     * Save a confinedSpacePermit.
     *
     * @param confinedSpacePermitDTO the entity to save.
     * @return the persisted entity.
     */
    ConfinedSpacePermitDTO save(ConfinedSpacePermitDTO confinedSpacePermitDTO);

    /**
     * Updates a confinedSpacePermit.
     *
     * @param confinedSpacePermitDTO the entity to update.
     * @return the persisted entity.
     */
    ConfinedSpacePermitDTO update(ConfinedSpacePermitDTO confinedSpacePermitDTO);

    /**
     * Partially updates a confinedSpacePermit.
     *
     * @param confinedSpacePermitDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ConfinedSpacePermitDTO> partialUpdate(ConfinedSpacePermitDTO confinedSpacePermitDTO);

    /**
     * Get all the confinedSpacePermits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ConfinedSpacePermitDTO> findAll(Pageable pageable);

    /**
     * Get all the confinedSpacePermits with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ConfinedSpacePermitDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" confinedSpacePermit.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ConfinedSpacePermitDTO> findOne(Long id);

    /**
     * Delete the "id" confinedSpacePermit.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
