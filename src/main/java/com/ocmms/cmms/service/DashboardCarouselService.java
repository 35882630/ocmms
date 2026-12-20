package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.DashboardCarouselDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.DashboardCarousel}.
 */
public interface DashboardCarouselService {
    /**
     * Save a dashboardCarousel.
     *
     * @param dashboardCarouselDTO the entity to save.
     * @return the persisted entity.
     */
    DashboardCarouselDTO save(DashboardCarouselDTO dashboardCarouselDTO);

    /**
     * Updates a dashboardCarousel.
     *
     * @param dashboardCarouselDTO the entity to update.
     * @return the persisted entity.
     */
    DashboardCarouselDTO update(DashboardCarouselDTO dashboardCarouselDTO);

    /**
     * Partially updates a dashboardCarousel.
     *
     * @param dashboardCarouselDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DashboardCarouselDTO> partialUpdate(DashboardCarouselDTO dashboardCarouselDTO);

    /**
     * Get the "id" dashboardCarousel.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DashboardCarouselDTO> findOne(Long id);

    /**
     * Delete the "id" dashboardCarousel.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
