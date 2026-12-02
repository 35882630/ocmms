package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.DashboardTopicDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.DashboardTopic}.
 */
public interface DashboardTopicService {
    /**
     * Save a dashboardTopic.
     *
     * @param dashboardTopicDTO the entity to save.
     * @return the persisted entity.
     */
    DashboardTopicDTO save(DashboardTopicDTO dashboardTopicDTO);

    /**
     * Updates a dashboardTopic.
     *
     * @param dashboardTopicDTO the entity to update.
     * @return the persisted entity.
     */
    DashboardTopicDTO update(DashboardTopicDTO dashboardTopicDTO);

    /**
     * Partially updates a dashboardTopic.
     *
     * @param dashboardTopicDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DashboardTopicDTO> partialUpdate(DashboardTopicDTO dashboardTopicDTO);

    /**
     * Get the "id" dashboardTopic.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DashboardTopicDTO> findOne(Long id);

    /**
     * Delete the "id" dashboardTopic.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
