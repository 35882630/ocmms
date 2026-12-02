package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.SolarInverterRealtimeDataDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.SolarInverterRealtimeData}.
 */
public interface SolarInverterRealtimeDataService {
    /**
     * Save a solarInverterRealtimeData.
     *
     * @param solarInverterRealtimeDataDTO the entity to save.
     * @return the persisted entity.
     */
    SolarInverterRealtimeDataDTO save(SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO);

    /**
     * Updates a solarInverterRealtimeData.
     *
     * @param solarInverterRealtimeDataDTO the entity to update.
     * @return the persisted entity.
     */
    SolarInverterRealtimeDataDTO update(SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO);

    /**
     * Partially updates a solarInverterRealtimeData.
     *
     * @param solarInverterRealtimeDataDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SolarInverterRealtimeDataDTO> partialUpdate(SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO);

    /**
     * Get all the solarInverterRealtimeDatas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SolarInverterRealtimeDataDTO> findAll(Pageable pageable);

    /**
     * Get all the solarInverterRealtimeDatas with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SolarInverterRealtimeDataDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" solarInverterRealtimeData.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SolarInverterRealtimeDataDTO> findOne(Long id);

    /**
     * Delete the "id" solarInverterRealtimeData.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
