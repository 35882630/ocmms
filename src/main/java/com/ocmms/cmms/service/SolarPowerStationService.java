package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.SolarPowerStationDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.SolarPowerStation}.
 */
public interface SolarPowerStationService {
    /**
     * Save a solarPowerStation.
     *
     * @param solarPowerStationDTO the entity to save.
     * @return the persisted entity.
     */
    SolarPowerStationDTO save(SolarPowerStationDTO solarPowerStationDTO);

    /**
     * Updates a solarPowerStation.
     *
     * @param solarPowerStationDTO the entity to update.
     * @return the persisted entity.
     */
    SolarPowerStationDTO update(SolarPowerStationDTO solarPowerStationDTO);

    /**
     * Partially updates a solarPowerStation.
     *
     * @param solarPowerStationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SolarPowerStationDTO> partialUpdate(SolarPowerStationDTO solarPowerStationDTO);

    /**
     * Get the "id" solarPowerStation.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SolarPowerStationDTO> findOne(Long id);

    /**
     * Delete the "id" solarPowerStation.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
