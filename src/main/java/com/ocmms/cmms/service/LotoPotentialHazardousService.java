package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.LotoPotentialHazardousDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.LotoPotentialHazardous}.
 */
public interface LotoPotentialHazardousService {
    /**
     * Save a lotoPotentialHazardous.
     *
     * @param lotoPotentialHazardousDTO the entity to save.
     * @return the persisted entity.
     */
    LotoPotentialHazardousDTO save(LotoPotentialHazardousDTO lotoPotentialHazardousDTO);

    /**
     * Updates a lotoPotentialHazardous.
     *
     * @param lotoPotentialHazardousDTO the entity to update.
     * @return the persisted entity.
     */
    LotoPotentialHazardousDTO update(LotoPotentialHazardousDTO lotoPotentialHazardousDTO);

    /**
     * Partially updates a lotoPotentialHazardous.
     *
     * @param lotoPotentialHazardousDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<LotoPotentialHazardousDTO> partialUpdate(LotoPotentialHazardousDTO lotoPotentialHazardousDTO);

    /**
     * Get the "id" lotoPotentialHazardous.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<LotoPotentialHazardousDTO> findOne(Long id);

    /**
     * Delete the "id" lotoPotentialHazardous.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
