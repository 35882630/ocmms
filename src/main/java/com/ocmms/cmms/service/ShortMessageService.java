package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ShortMessageDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ShortMessage}.
 */
public interface ShortMessageService {
    /**
     * Save a shortMessage.
     *
     * @param shortMessageDTO the entity to save.
     * @return the persisted entity.
     */
    ShortMessageDTO save(ShortMessageDTO shortMessageDTO);

    /**
     * Updates a shortMessage.
     *
     * @param shortMessageDTO the entity to update.
     * @return the persisted entity.
     */
    ShortMessageDTO update(ShortMessageDTO shortMessageDTO);

    /**
     * Partially updates a shortMessage.
     *
     * @param shortMessageDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ShortMessageDTO> partialUpdate(ShortMessageDTO shortMessageDTO);

    /**
     * Get all the shortMessages with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ShortMessageDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" shortMessage.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ShortMessageDTO> findOne(Long id);

    /**
     * Delete the "id" shortMessage.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
