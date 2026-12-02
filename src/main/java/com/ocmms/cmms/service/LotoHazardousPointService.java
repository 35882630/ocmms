package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.LotoHazardousPointDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.LotoHazardousPoint}.
 */
public interface LotoHazardousPointService {
    /**
     * Save a lotoHazardousPoint.
     *
     * @param lotoHazardousPointDTO the entity to save.
     * @return the persisted entity.
     */
    LotoHazardousPointDTO save(LotoHazardousPointDTO lotoHazardousPointDTO);

    /**
     * Updates a lotoHazardousPoint.
     *
     * @param lotoHazardousPointDTO the entity to update.
     * @return the persisted entity.
     */
    LotoHazardousPointDTO update(LotoHazardousPointDTO lotoHazardousPointDTO);

    /**
     * Partially updates a lotoHazardousPoint.
     *
     * @param lotoHazardousPointDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<LotoHazardousPointDTO> partialUpdate(LotoHazardousPointDTO lotoHazardousPointDTO);

    /**
     * Get all the lotoHazardousPoints with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<LotoHazardousPointDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" lotoHazardousPoint.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<LotoHazardousPointDTO> findOne(Long id);

    /**
     * Delete the "id" lotoHazardousPoint.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
