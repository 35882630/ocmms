package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.OtDeviceDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.OtDevice}.
 */
public interface OtDeviceService {
    /**
     * Save a otDevice.
     *
     * @param otDeviceDTO the entity to save.
     * @return the persisted entity.
     */
    OtDeviceDTO save(OtDeviceDTO otDeviceDTO);

    /**
     * Updates a otDevice.
     *
     * @param otDeviceDTO the entity to update.
     * @return the persisted entity.
     */
    OtDeviceDTO update(OtDeviceDTO otDeviceDTO);

    /**
     * Partially updates a otDevice.
     *
     * @param otDeviceDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<OtDeviceDTO> partialUpdate(OtDeviceDTO otDeviceDTO);

    /**
     * Get the "id" otDevice.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<OtDeviceDTO> findOne(Long id);

    /**
     * Delete the "id" otDevice.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
