package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProductItemDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProductItem}.
 */
public interface ProductItemService {
    /**
     * Save a productItem.
     *
     * @param productItemDTO the entity to save.
     * @return the persisted entity.
     */
    ProductItemDTO save(ProductItemDTO productItemDTO);

    /**
     * Updates a productItem.
     *
     * @param productItemDTO the entity to update.
     * @return the persisted entity.
     */
    ProductItemDTO update(ProductItemDTO productItemDTO);

    /**
     * Partially updates a productItem.
     *
     * @param productItemDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProductItemDTO> partialUpdate(ProductItemDTO productItemDTO);

    /**
     * Get all the productItems with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProductItemDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" productItem.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProductItemDTO> findOne(Long id);

    /**
     * Delete the "id" productItem.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
