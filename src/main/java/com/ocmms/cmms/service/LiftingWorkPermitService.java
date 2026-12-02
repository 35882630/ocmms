package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.LiftingWorkPermitDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.LiftingWorkPermit}.
 */
public interface LiftingWorkPermitService {
    /**
     * Save a liftingWorkPermit.
     *
     * @param liftingWorkPermitDTO the entity to save.
     * @return the persisted entity.
     */
    LiftingWorkPermitDTO save(LiftingWorkPermitDTO liftingWorkPermitDTO);

    /**
     * Updates a liftingWorkPermit.
     *
     * @param liftingWorkPermitDTO the entity to update.
     * @return the persisted entity.
     */
    LiftingWorkPermitDTO update(LiftingWorkPermitDTO liftingWorkPermitDTO);

    /**
     * Partially updates a liftingWorkPermit.
     *
     * @param liftingWorkPermitDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<LiftingWorkPermitDTO> partialUpdate(LiftingWorkPermitDTO liftingWorkPermitDTO);

    /**
     * Get all the liftingWorkPermits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<LiftingWorkPermitDTO> findAll(Pageable pageable);

    /**
     * Get all the liftingWorkPermits with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<LiftingWorkPermitDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" liftingWorkPermit.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<LiftingWorkPermitDTO> findOne(Long id);

    /**
     * Delete the "id" liftingWorkPermit.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
