package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.DocumentAccessDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.DocumentAccess}.
 */
public interface DocumentAccessService {
    /**
     * Save a documentAccess.
     *
     * @param documentAccessDTO the entity to save.
     * @return the persisted entity.
     */
    DocumentAccessDTO save(DocumentAccessDTO documentAccessDTO);

    /**
     * Updates a documentAccess.
     *
     * @param documentAccessDTO the entity to update.
     * @return the persisted entity.
     */
    DocumentAccessDTO update(DocumentAccessDTO documentAccessDTO);

    /**
     * Partially updates a documentAccess.
     *
     * @param documentAccessDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DocumentAccessDTO> partialUpdate(DocumentAccessDTO documentAccessDTO);

    /**
     * Get all the documentAccesses.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<DocumentAccessDTO> findAll(Pageable pageable);

    /**
     * Get all the documentAccesses with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<DocumentAccessDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" documentAccess.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DocumentAccessDTO> findOne(Long id);

    /**
     * Delete the "id" documentAccess.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
