package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.EhssCriticalTypeDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.EhssCriticalType}.
 */
public interface EhssCriticalTypeService {
    /**
     * Save a ehssCriticalType.
     *
     * @param ehssCriticalTypeDTO the entity to save.
     * @return the persisted entity.
     */
    EhssCriticalTypeDTO save(EhssCriticalTypeDTO ehssCriticalTypeDTO);

    /**
     * Updates a ehssCriticalType.
     *
     * @param ehssCriticalTypeDTO the entity to update.
     * @return the persisted entity.
     */
    EhssCriticalTypeDTO update(EhssCriticalTypeDTO ehssCriticalTypeDTO);

    /**
     * Partially updates a ehssCriticalType.
     *
     * @param ehssCriticalTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<EhssCriticalTypeDTO> partialUpdate(EhssCriticalTypeDTO ehssCriticalTypeDTO);

    /**
     * Get all the ehssCriticalTypes with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<EhssCriticalTypeDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" ehssCriticalType.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<EhssCriticalTypeDTO> findOne(Long id);

    /**
     * Delete the "id" ehssCriticalType.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
