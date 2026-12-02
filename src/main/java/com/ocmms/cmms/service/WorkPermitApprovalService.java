package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WorkPermitApprovalDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WorkPermitApproval}.
 */
public interface WorkPermitApprovalService {
    /**
     * Save a workPermitApproval.
     *
     * @param workPermitApprovalDTO the entity to save.
     * @return the persisted entity.
     */
    WorkPermitApprovalDTO save(WorkPermitApprovalDTO workPermitApprovalDTO);

    /**
     * Updates a workPermitApproval.
     *
     * @param workPermitApprovalDTO the entity to update.
     * @return the persisted entity.
     */
    WorkPermitApprovalDTO update(WorkPermitApprovalDTO workPermitApprovalDTO);

    /**
     * Partially updates a workPermitApproval.
     *
     * @param workPermitApprovalDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WorkPermitApprovalDTO> partialUpdate(WorkPermitApprovalDTO workPermitApprovalDTO);

    /**
     * Get all the workPermitApprovals.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WorkPermitApprovalDTO> findAll(Pageable pageable);

    /**
     * Get all the workPermitApprovals with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WorkPermitApprovalDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" workPermitApproval.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WorkPermitApprovalDTO> findOne(Long id);

    /**
     * Delete the "id" workPermitApproval.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
