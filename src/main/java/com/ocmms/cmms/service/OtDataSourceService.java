package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.OtDataSourceDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.OtDataSource}.
 */
public interface OtDataSourceService {
    /**
     * Save a otDataSource.
     *
     * @param otDataSourceDTO the entity to save.
     * @return the persisted entity.
     */
    OtDataSourceDTO save(OtDataSourceDTO otDataSourceDTO);

    /**
     * Updates a otDataSource.
     *
     * @param otDataSourceDTO the entity to update.
     * @return the persisted entity.
     */
    OtDataSourceDTO update(OtDataSourceDTO otDataSourceDTO);

    /**
     * Partially updates a otDataSource.
     *
     * @param otDataSourceDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<OtDataSourceDTO> partialUpdate(OtDataSourceDTO otDataSourceDTO);

    /**
     * Get all the otDataSources with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<OtDataSourceDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" otDataSource.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<OtDataSourceDTO> findOne(Long id);

    /**
     * Delete the "id" otDataSource.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
