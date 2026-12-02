package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.DashboardSubTopic}.
 */
public interface DashboardSubTopicService {
    /**
     * Save a dashboardSubTopic.
     *
     * @param dashboardSubTopicDTO the entity to save.
     * @return the persisted entity.
     */
    DashboardSubTopicDTO save(DashboardSubTopicDTO dashboardSubTopicDTO);

    /**
     * Updates a dashboardSubTopic.
     *
     * @param dashboardSubTopicDTO the entity to update.
     * @return the persisted entity.
     */
    DashboardSubTopicDTO update(DashboardSubTopicDTO dashboardSubTopicDTO);

    /**
     * Partially updates a dashboardSubTopic.
     *
     * @param dashboardSubTopicDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DashboardSubTopicDTO> partialUpdate(DashboardSubTopicDTO dashboardSubTopicDTO);

    /**
     * Get all the dashboardSubTopics with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<DashboardSubTopicDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" dashboardSubTopic.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DashboardSubTopicDTO> findOne(Long id);

    /**
     * Delete the "id" dashboardSubTopic.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
