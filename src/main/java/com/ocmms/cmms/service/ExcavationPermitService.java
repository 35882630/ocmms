package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ExcavationPermitDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ExcavationPermit}.
 */
public interface ExcavationPermitService {
    /**
     * Save a excavationPermit.
     *
     * @param excavationPermitDTO the entity to save.
     * @return the persisted entity.
     */
    ExcavationPermitDTO save(ExcavationPermitDTO excavationPermitDTO);

    /**
     * Updates a excavationPermit.
     *
     * @param excavationPermitDTO the entity to update.
     * @return the persisted entity.
     */
    ExcavationPermitDTO update(ExcavationPermitDTO excavationPermitDTO);

    /**
     * Partially updates a excavationPermit.
     *
     * @param excavationPermitDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ExcavationPermitDTO> partialUpdate(ExcavationPermitDTO excavationPermitDTO);

    /**
     * Get all the excavationPermits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ExcavationPermitDTO> findAll(Pageable pageable);

    /**
     * Get all the excavationPermits with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ExcavationPermitDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" excavationPermit.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ExcavationPermitDTO> findOne(Long id);

    /**
     * Delete the "id" excavationPermit.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
