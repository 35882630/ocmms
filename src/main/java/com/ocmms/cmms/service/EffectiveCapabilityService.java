package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.EffectiveCapabilityDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.EffectiveCapability}.
 */
public interface EffectiveCapabilityService {
    /**
     * Save a effectiveCapability.
     *
     * @param effectiveCapabilityDTO the entity to save.
     * @return the persisted entity.
     */
    EffectiveCapabilityDTO save(EffectiveCapabilityDTO effectiveCapabilityDTO);

    /**
     * Updates a effectiveCapability.
     *
     * @param effectiveCapabilityDTO the entity to update.
     * @return the persisted entity.
     */
    EffectiveCapabilityDTO update(EffectiveCapabilityDTO effectiveCapabilityDTO);

    /**
     * Partially updates a effectiveCapability.
     *
     * @param effectiveCapabilityDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<EffectiveCapabilityDTO> partialUpdate(EffectiveCapabilityDTO effectiveCapabilityDTO);

    /**
     * Get all the effectiveCapabilities with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<EffectiveCapabilityDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" effectiveCapability.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<EffectiveCapabilityDTO> findOne(Long id);

    /**
     * Delete the "id" effectiveCapability.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
