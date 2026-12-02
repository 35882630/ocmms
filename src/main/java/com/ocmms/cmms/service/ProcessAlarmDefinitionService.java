package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProcessAlarmDefinitionDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProcessAlarmDefinition}.
 */
public interface ProcessAlarmDefinitionService {
    /**
     * Save a processAlarmDefinition.
     *
     * @param processAlarmDefinitionDTO the entity to save.
     * @return the persisted entity.
     */
    ProcessAlarmDefinitionDTO save(ProcessAlarmDefinitionDTO processAlarmDefinitionDTO);

    /**
     * Updates a processAlarmDefinition.
     *
     * @param processAlarmDefinitionDTO the entity to update.
     * @return the persisted entity.
     */
    ProcessAlarmDefinitionDTO update(ProcessAlarmDefinitionDTO processAlarmDefinitionDTO);

    /**
     * Partially updates a processAlarmDefinition.
     *
     * @param processAlarmDefinitionDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProcessAlarmDefinitionDTO> partialUpdate(ProcessAlarmDefinitionDTO processAlarmDefinitionDTO);

    /**
     * Get all the processAlarmDefinitions with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProcessAlarmDefinitionDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" processAlarmDefinition.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProcessAlarmDefinitionDTO> findOne(Long id);

    /**
     * Delete the "id" processAlarmDefinition.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
