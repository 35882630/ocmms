package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.SolarGenerationHistoryDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.SolarGenerationHistory}.
 */
public interface SolarGenerationHistoryService {
    /**
     * Save a solarGenerationHistory.
     *
     * @param solarGenerationHistoryDTO the entity to save.
     * @return the persisted entity.
     */
    SolarGenerationHistoryDTO save(SolarGenerationHistoryDTO solarGenerationHistoryDTO);

    /**
     * Updates a solarGenerationHistory.
     *
     * @param solarGenerationHistoryDTO the entity to update.
     * @return the persisted entity.
     */
    SolarGenerationHistoryDTO update(SolarGenerationHistoryDTO solarGenerationHistoryDTO);

    /**
     * Partially updates a solarGenerationHistory.
     *
     * @param solarGenerationHistoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SolarGenerationHistoryDTO> partialUpdate(SolarGenerationHistoryDTO solarGenerationHistoryDTO);

    /**
     * Get all the solarGenerationHistories with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SolarGenerationHistoryDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" solarGenerationHistory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SolarGenerationHistoryDTO> findOne(Long id);

    /**
     * Delete the "id" solarGenerationHistory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
