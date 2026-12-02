package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.DashboardPeriodTypeDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.DashboardPeriodType}.
 */
public interface DashboardPeriodTypeService {
    /**
     * Save a dashboardPeriodType.
     *
     * @param dashboardPeriodTypeDTO the entity to save.
     * @return the persisted entity.
     */
    DashboardPeriodTypeDTO save(DashboardPeriodTypeDTO dashboardPeriodTypeDTO);

    /**
     * Updates a dashboardPeriodType.
     *
     * @param dashboardPeriodTypeDTO the entity to update.
     * @return the persisted entity.
     */
    DashboardPeriodTypeDTO update(DashboardPeriodTypeDTO dashboardPeriodTypeDTO);

    /**
     * Partially updates a dashboardPeriodType.
     *
     * @param dashboardPeriodTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DashboardPeriodTypeDTO> partialUpdate(DashboardPeriodTypeDTO dashboardPeriodTypeDTO);

    /**
     * Get the "id" dashboardPeriodType.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DashboardPeriodTypeDTO> findOne(Long id);

    /**
     * Delete the "id" dashboardPeriodType.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
