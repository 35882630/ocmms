package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.LowTemperatureWorkPermitDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.LowTemperatureWorkPermit}.
 */
public interface LowTemperatureWorkPermitService {
    /**
     * Save a lowTemperatureWorkPermit.
     *
     * @param lowTemperatureWorkPermitDTO the entity to save.
     * @return the persisted entity.
     */
    LowTemperatureWorkPermitDTO save(LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO);

    /**
     * Updates a lowTemperatureWorkPermit.
     *
     * @param lowTemperatureWorkPermitDTO the entity to update.
     * @return the persisted entity.
     */
    LowTemperatureWorkPermitDTO update(LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO);

    /**
     * Partially updates a lowTemperatureWorkPermit.
     *
     * @param lowTemperatureWorkPermitDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<LowTemperatureWorkPermitDTO> partialUpdate(LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO);

    /**
     * Get all the lowTemperatureWorkPermits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<LowTemperatureWorkPermitDTO> findAll(Pageable pageable);

    /**
     * Get all the lowTemperatureWorkPermits with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<LowTemperatureWorkPermitDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" lowTemperatureWorkPermit.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<LowTemperatureWorkPermitDTO> findOne(Long id);

    /**
     * Delete the "id" lowTemperatureWorkPermit.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
