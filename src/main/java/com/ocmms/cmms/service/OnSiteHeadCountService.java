package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.OnSiteHeadCountDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.OnSiteHeadCount}.
 */
public interface OnSiteHeadCountService {
    /**
     * Save a onSiteHeadCount.
     *
     * @param onSiteHeadCountDTO the entity to save.
     * @return the persisted entity.
     */
    OnSiteHeadCountDTO save(OnSiteHeadCountDTO onSiteHeadCountDTO);

    /**
     * Updates a onSiteHeadCount.
     *
     * @param onSiteHeadCountDTO the entity to update.
     * @return the persisted entity.
     */
    OnSiteHeadCountDTO update(OnSiteHeadCountDTO onSiteHeadCountDTO);

    /**
     * Partially updates a onSiteHeadCount.
     *
     * @param onSiteHeadCountDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<OnSiteHeadCountDTO> partialUpdate(OnSiteHeadCountDTO onSiteHeadCountDTO);

    /**
     * Get the "id" onSiteHeadCount.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<OnSiteHeadCountDTO> findOne(Long id);

    /**
     * Delete the "id" onSiteHeadCount.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
