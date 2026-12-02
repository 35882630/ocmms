package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WorkAtHeightPermitDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WorkAtHeightPermit}.
 */
public interface WorkAtHeightPermitService {
    /**
     * Save a workAtHeightPermit.
     *
     * @param workAtHeightPermitDTO the entity to save.
     * @return the persisted entity.
     */
    WorkAtHeightPermitDTO save(WorkAtHeightPermitDTO workAtHeightPermitDTO);

    /**
     * Updates a workAtHeightPermit.
     *
     * @param workAtHeightPermitDTO the entity to update.
     * @return the persisted entity.
     */
    WorkAtHeightPermitDTO update(WorkAtHeightPermitDTO workAtHeightPermitDTO);

    /**
     * Partially updates a workAtHeightPermit.
     *
     * @param workAtHeightPermitDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WorkAtHeightPermitDTO> partialUpdate(WorkAtHeightPermitDTO workAtHeightPermitDTO);

    /**
     * Get all the workAtHeightPermits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WorkAtHeightPermitDTO> findAll(Pageable pageable);

    /**
     * Get all the workAtHeightPermits with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WorkAtHeightPermitDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" workAtHeightPermit.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WorkAtHeightPermitDTO> findOne(Long id);

    /**
     * Delete the "id" workAtHeightPermit.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
