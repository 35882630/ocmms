package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WorkPermitRiskAnalysisDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WorkPermitRiskAnalysis}.
 */
public interface WorkPermitRiskAnalysisService {
    /**
     * Save a workPermitRiskAnalysis.
     *
     * @param workPermitRiskAnalysisDTO the entity to save.
     * @return the persisted entity.
     */
    WorkPermitRiskAnalysisDTO save(WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO);

    /**
     * Updates a workPermitRiskAnalysis.
     *
     * @param workPermitRiskAnalysisDTO the entity to update.
     * @return the persisted entity.
     */
    WorkPermitRiskAnalysisDTO update(WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO);

    /**
     * Partially updates a workPermitRiskAnalysis.
     *
     * @param workPermitRiskAnalysisDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WorkPermitRiskAnalysisDTO> partialUpdate(WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO);

    /**
     * Get all the workPermitRiskAnalyses with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WorkPermitRiskAnalysisDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" workPermitRiskAnalysis.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WorkPermitRiskAnalysisDTO> findOne(Long id);

    /**
     * Delete the "id" workPermitRiskAnalysis.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
