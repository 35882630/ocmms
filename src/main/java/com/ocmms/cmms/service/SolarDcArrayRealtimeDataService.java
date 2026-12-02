package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.SolarDcArrayRealtimeDataDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.SolarDcArrayRealtimeData}.
 */
public interface SolarDcArrayRealtimeDataService {
    /**
     * Save a solarDcArrayRealtimeData.
     *
     * @param solarDcArrayRealtimeDataDTO the entity to save.
     * @return the persisted entity.
     */
    SolarDcArrayRealtimeDataDTO save(SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO);

    /**
     * Updates a solarDcArrayRealtimeData.
     *
     * @param solarDcArrayRealtimeDataDTO the entity to update.
     * @return the persisted entity.
     */
    SolarDcArrayRealtimeDataDTO update(SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO);

    /**
     * Partially updates a solarDcArrayRealtimeData.
     *
     * @param solarDcArrayRealtimeDataDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SolarDcArrayRealtimeDataDTO> partialUpdate(SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO);

    /**
     * Get all the solarDcArrayRealtimeDatas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SolarDcArrayRealtimeDataDTO> findAll(Pageable pageable);

    /**
     * Get all the solarDcArrayRealtimeDatas with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SolarDcArrayRealtimeDataDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" solarDcArrayRealtimeData.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SolarDcArrayRealtimeDataDTO> findOne(Long id);

    /**
     * Delete the "id" solarDcArrayRealtimeData.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
