package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WorkPermitPpeDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WorkPermitPpe}.
 */
public interface WorkPermitPpeService {
    /**
     * Save a workPermitPpe.
     *
     * @param workPermitPpeDTO the entity to save.
     * @return the persisted entity.
     */
    WorkPermitPpeDTO save(WorkPermitPpeDTO workPermitPpeDTO);

    /**
     * Updates a workPermitPpe.
     *
     * @param workPermitPpeDTO the entity to update.
     * @return the persisted entity.
     */
    WorkPermitPpeDTO update(WorkPermitPpeDTO workPermitPpeDTO);

    /**
     * Partially updates a workPermitPpe.
     *
     * @param workPermitPpeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WorkPermitPpeDTO> partialUpdate(WorkPermitPpeDTO workPermitPpeDTO);

    /**
     * Get all the workPermitPpes with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WorkPermitPpeDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" workPermitPpe.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WorkPermitPpeDTO> findOne(Long id);

    /**
     * Delete the "id" workPermitPpe.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
