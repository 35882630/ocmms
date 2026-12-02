package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.HotWorkPermitDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.HotWorkPermit}.
 */
public interface HotWorkPermitService {
    /**
     * Save a hotWorkPermit.
     *
     * @param hotWorkPermitDTO the entity to save.
     * @return the persisted entity.
     */
    HotWorkPermitDTO save(HotWorkPermitDTO hotWorkPermitDTO);

    /**
     * Updates a hotWorkPermit.
     *
     * @param hotWorkPermitDTO the entity to update.
     * @return the persisted entity.
     */
    HotWorkPermitDTO update(HotWorkPermitDTO hotWorkPermitDTO);

    /**
     * Partially updates a hotWorkPermit.
     *
     * @param hotWorkPermitDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<HotWorkPermitDTO> partialUpdate(HotWorkPermitDTO hotWorkPermitDTO);

    /**
     * Get all the hotWorkPermits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<HotWorkPermitDTO> findAll(Pageable pageable);

    /**
     * Get all the hotWorkPermits with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<HotWorkPermitDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" hotWorkPermit.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<HotWorkPermitDTO> findOne(Long id);

    /**
     * Delete the "id" hotWorkPermit.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
