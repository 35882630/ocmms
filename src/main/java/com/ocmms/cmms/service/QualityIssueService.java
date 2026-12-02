package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.QualityIssueDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.QualityIssue}.
 */
public interface QualityIssueService {
    /**
     * Save a qualityIssue.
     *
     * @param qualityIssueDTO the entity to save.
     * @return the persisted entity.
     */
    QualityIssueDTO save(QualityIssueDTO qualityIssueDTO);

    /**
     * Updates a qualityIssue.
     *
     * @param qualityIssueDTO the entity to update.
     * @return the persisted entity.
     */
    QualityIssueDTO update(QualityIssueDTO qualityIssueDTO);

    /**
     * Partially updates a qualityIssue.
     *
     * @param qualityIssueDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<QualityIssueDTO> partialUpdate(QualityIssueDTO qualityIssueDTO);

    /**
     * Get all the qualityIssues with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<QualityIssueDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" qualityIssue.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<QualityIssueDTO> findOne(Long id);

    /**
     * Delete the "id" qualityIssue.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
