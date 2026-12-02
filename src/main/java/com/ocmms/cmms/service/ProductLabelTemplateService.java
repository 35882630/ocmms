package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProductLabelTemplateDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProductLabelTemplate}.
 */
public interface ProductLabelTemplateService {
    /**
     * Save a productLabelTemplate.
     *
     * @param productLabelTemplateDTO the entity to save.
     * @return the persisted entity.
     */
    ProductLabelTemplateDTO save(ProductLabelTemplateDTO productLabelTemplateDTO);

    /**
     * Updates a productLabelTemplate.
     *
     * @param productLabelTemplateDTO the entity to update.
     * @return the persisted entity.
     */
    ProductLabelTemplateDTO update(ProductLabelTemplateDTO productLabelTemplateDTO);

    /**
     * Partially updates a productLabelTemplate.
     *
     * @param productLabelTemplateDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProductLabelTemplateDTO> partialUpdate(ProductLabelTemplateDTO productLabelTemplateDTO);

    /**
     * Get all the productLabelTemplates with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProductLabelTemplateDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" productLabelTemplate.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProductLabelTemplateDTO> findOne(Long id);

    /**
     * Delete the "id" productLabelTemplate.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
