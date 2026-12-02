package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.OnStreamFactorDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.OnStreamFactor}.
 */
public interface OnStreamFactorService {
    /**
     * Save a onStreamFactor.
     *
     * @param onStreamFactorDTO the entity to save.
     * @return the persisted entity.
     */
    OnStreamFactorDTO save(OnStreamFactorDTO onStreamFactorDTO);

    /**
     * Updates a onStreamFactor.
     *
     * @param onStreamFactorDTO the entity to update.
     * @return the persisted entity.
     */
    OnStreamFactorDTO update(OnStreamFactorDTO onStreamFactorDTO);

    /**
     * Partially updates a onStreamFactor.
     *
     * @param onStreamFactorDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<OnStreamFactorDTO> partialUpdate(OnStreamFactorDTO onStreamFactorDTO);

    /**
     * Get all the onStreamFactors with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<OnStreamFactorDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" onStreamFactor.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<OnStreamFactorDTO> findOne(Long id);

    /**
     * Delete the "id" onStreamFactor.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
