package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProductGradeDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProductGrade}.
 */
public interface ProductGradeService {
    /**
     * Save a productGrade.
     *
     * @param productGradeDTO the entity to save.
     * @return the persisted entity.
     */
    ProductGradeDTO save(ProductGradeDTO productGradeDTO);

    /**
     * Updates a productGrade.
     *
     * @param productGradeDTO the entity to update.
     * @return the persisted entity.
     */
    ProductGradeDTO update(ProductGradeDTO productGradeDTO);

    /**
     * Partially updates a productGrade.
     *
     * @param productGradeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProductGradeDTO> partialUpdate(ProductGradeDTO productGradeDTO);

    /**
     * Get all the productGrades with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProductGradeDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" productGrade.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProductGradeDTO> findOne(Long id);

    /**
     * Delete the "id" productGrade.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
