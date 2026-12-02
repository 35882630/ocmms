package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.FixedAssetDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.FixedAsset}.
 */
public interface FixedAssetService {
    /**
     * Save a fixedAsset.
     *
     * @param fixedAssetDTO the entity to save.
     * @return the persisted entity.
     */
    FixedAssetDTO save(FixedAssetDTO fixedAssetDTO);

    /**
     * Updates a fixedAsset.
     *
     * @param fixedAssetDTO the entity to update.
     * @return the persisted entity.
     */
    FixedAssetDTO update(FixedAssetDTO fixedAssetDTO);

    /**
     * Partially updates a fixedAsset.
     *
     * @param fixedAssetDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<FixedAssetDTO> partialUpdate(FixedAssetDTO fixedAssetDTO);

    /**
     * Get all the fixedAssets with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<FixedAssetDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" fixedAsset.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<FixedAssetDTO> findOne(Long id);

    /**
     * Delete the "id" fixedAsset.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
