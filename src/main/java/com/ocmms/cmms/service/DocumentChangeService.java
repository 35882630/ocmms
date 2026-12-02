package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.DocumentChangeDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.DocumentChange}.
 */
public interface DocumentChangeService {
    /**
     * Save a documentChange.
     *
     * @param documentChangeDTO the entity to save.
     * @return the persisted entity.
     */
    DocumentChangeDTO save(DocumentChangeDTO documentChangeDTO);

    /**
     * Updates a documentChange.
     *
     * @param documentChangeDTO the entity to update.
     * @return the persisted entity.
     */
    DocumentChangeDTO update(DocumentChangeDTO documentChangeDTO);

    /**
     * Partially updates a documentChange.
     *
     * @param documentChangeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DocumentChangeDTO> partialUpdate(DocumentChangeDTO documentChangeDTO);

    /**
     * Get all the documentChanges with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<DocumentChangeDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" documentChange.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DocumentChangeDTO> findOne(Long id);

    /**
     * Delete the "id" documentChange.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
