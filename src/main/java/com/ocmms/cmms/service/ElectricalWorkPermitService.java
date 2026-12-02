package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ElectricalWorkPermitDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ElectricalWorkPermit}.
 */
public interface ElectricalWorkPermitService {
    /**
     * Save a electricalWorkPermit.
     *
     * @param electricalWorkPermitDTO the entity to save.
     * @return the persisted entity.
     */
    ElectricalWorkPermitDTO save(ElectricalWorkPermitDTO electricalWorkPermitDTO);

    /**
     * Updates a electricalWorkPermit.
     *
     * @param electricalWorkPermitDTO the entity to update.
     * @return the persisted entity.
     */
    ElectricalWorkPermitDTO update(ElectricalWorkPermitDTO electricalWorkPermitDTO);

    /**
     * Partially updates a electricalWorkPermit.
     *
     * @param electricalWorkPermitDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ElectricalWorkPermitDTO> partialUpdate(ElectricalWorkPermitDTO electricalWorkPermitDTO);

    /**
     * Get all the electricalWorkPermits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ElectricalWorkPermitDTO> findAll(Pageable pageable);

    /**
     * Get all the electricalWorkPermits with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ElectricalWorkPermitDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" electricalWorkPermit.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ElectricalWorkPermitDTO> findOne(Long id);

    /**
     * Delete the "id" electricalWorkPermit.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
