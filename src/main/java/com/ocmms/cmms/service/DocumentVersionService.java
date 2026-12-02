package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.DocumentVersionDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.DocumentVersion}.
 */
public interface DocumentVersionService {
    /**
     * Save a documentVersion.
     *
     * @param documentVersionDTO the entity to save.
     * @return the persisted entity.
     */
    DocumentVersionDTO save(DocumentVersionDTO documentVersionDTO);

    /**
     * Updates a documentVersion.
     *
     * @param documentVersionDTO the entity to update.
     * @return the persisted entity.
     */
    DocumentVersionDTO update(DocumentVersionDTO documentVersionDTO);

    /**
     * Partially updates a documentVersion.
     *
     * @param documentVersionDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DocumentVersionDTO> partialUpdate(DocumentVersionDTO documentVersionDTO);

    /**
     * Get all the documentVersions with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<DocumentVersionDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" documentVersion.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DocumentVersionDTO> findOne(Long id);

    /**
     * Delete the "id" documentVersion.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
