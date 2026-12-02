package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.SolarPanelModelDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.SolarPanelModel}.
 */
public interface SolarPanelModelService {
    /**
     * Save a solarPanelModel.
     *
     * @param solarPanelModelDTO the entity to save.
     * @return the persisted entity.
     */
    SolarPanelModelDTO save(SolarPanelModelDTO solarPanelModelDTO);

    /**
     * Updates a solarPanelModel.
     *
     * @param solarPanelModelDTO the entity to update.
     * @return the persisted entity.
     */
    SolarPanelModelDTO update(SolarPanelModelDTO solarPanelModelDTO);

    /**
     * Partially updates a solarPanelModel.
     *
     * @param solarPanelModelDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SolarPanelModelDTO> partialUpdate(SolarPanelModelDTO solarPanelModelDTO);

    /**
     * Get all the solarPanelModels.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SolarPanelModelDTO> findAll(Pageable pageable);

    /**
     * Get the "id" solarPanelModel.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SolarPanelModelDTO> findOne(Long id);

    /**
     * Delete the "id" solarPanelModel.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
