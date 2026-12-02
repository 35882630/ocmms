package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.DashboardChartTypeDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.DashboardChartType}.
 */
public interface DashboardChartTypeService {
    /**
     * Save a dashboardChartType.
     *
     * @param dashboardChartTypeDTO the entity to save.
     * @return the persisted entity.
     */
    DashboardChartTypeDTO save(DashboardChartTypeDTO dashboardChartTypeDTO);

    /**
     * Updates a dashboardChartType.
     *
     * @param dashboardChartTypeDTO the entity to update.
     * @return the persisted entity.
     */
    DashboardChartTypeDTO update(DashboardChartTypeDTO dashboardChartTypeDTO);

    /**
     * Partially updates a dashboardChartType.
     *
     * @param dashboardChartTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DashboardChartTypeDTO> partialUpdate(DashboardChartTypeDTO dashboardChartTypeDTO);

    /**
     * Get the "id" dashboardChartType.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DashboardChartTypeDTO> findOne(Long id);

    /**
     * Delete the "id" dashboardChartType.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
