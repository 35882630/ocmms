package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.SolarInverterDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.SolarInverter}.
 */
public interface SolarInverterService {
    /**
     * Save a solarInverter.
     *
     * @param solarInverterDTO the entity to save.
     * @return the persisted entity.
     */
    SolarInverterDTO save(SolarInverterDTO solarInverterDTO);

    /**
     * Updates a solarInverter.
     *
     * @param solarInverterDTO the entity to update.
     * @return the persisted entity.
     */
    SolarInverterDTO update(SolarInverterDTO solarInverterDTO);

    /**
     * Partially updates a solarInverter.
     *
     * @param solarInverterDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SolarInverterDTO> partialUpdate(SolarInverterDTO solarInverterDTO);

    /**
     * Get all the solarInverters with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SolarInverterDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" solarInverter.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SolarInverterDTO> findOne(Long id);

    /**
     * Delete the "id" solarInverter.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
