package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.RfidTagDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.RfidTag}.
 */
public interface RfidTagService {
    /**
     * Save a rfidTag.
     *
     * @param rfidTagDTO the entity to save.
     * @return the persisted entity.
     */
    RfidTagDTO save(RfidTagDTO rfidTagDTO);

    /**
     * Updates a rfidTag.
     *
     * @param rfidTagDTO the entity to update.
     * @return the persisted entity.
     */
    RfidTagDTO update(RfidTagDTO rfidTagDTO);

    /**
     * Partially updates a rfidTag.
     *
     * @param rfidTagDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RfidTagDTO> partialUpdate(RfidTagDTO rfidTagDTO);

    /**
     * Get all the rfidTags with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RfidTagDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" rfidTag.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RfidTagDTO> findOne(Long id);

    /**
     * Delete the "id" rfidTag.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
