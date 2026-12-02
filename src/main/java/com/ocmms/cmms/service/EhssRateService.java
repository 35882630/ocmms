package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.EhssRateDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.EhssRate}.
 */
public interface EhssRateService {
    /**
     * Save a ehssRate.
     *
     * @param ehssRateDTO the entity to save.
     * @return the persisted entity.
     */
    EhssRateDTO save(EhssRateDTO ehssRateDTO);

    /**
     * Updates a ehssRate.
     *
     * @param ehssRateDTO the entity to update.
     * @return the persisted entity.
     */
    EhssRateDTO update(EhssRateDTO ehssRateDTO);

    /**
     * Partially updates a ehssRate.
     *
     * @param ehssRateDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<EhssRateDTO> partialUpdate(EhssRateDTO ehssRateDTO);

    /**
     * Get all the ehssRates with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<EhssRateDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" ehssRate.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<EhssRateDTO> findOne(Long id);

    /**
     * Delete the "id" ehssRate.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
