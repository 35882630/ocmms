package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.QualityRateDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.QualityRate}.
 */
public interface QualityRateService {
    /**
     * Save a qualityRate.
     *
     * @param qualityRateDTO the entity to save.
     * @return the persisted entity.
     */
    QualityRateDTO save(QualityRateDTO qualityRateDTO);

    /**
     * Updates a qualityRate.
     *
     * @param qualityRateDTO the entity to update.
     * @return the persisted entity.
     */
    QualityRateDTO update(QualityRateDTO qualityRateDTO);

    /**
     * Partially updates a qualityRate.
     *
     * @param qualityRateDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<QualityRateDTO> partialUpdate(QualityRateDTO qualityRateDTO);

    /**
     * Get all the qualityRates with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<QualityRateDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" qualityRate.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<QualityRateDTO> findOne(Long id);

    /**
     * Delete the "id" qualityRate.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
