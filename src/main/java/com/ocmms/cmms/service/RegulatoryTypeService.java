package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.RegulatoryTypeDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.RegulatoryType}.
 */
public interface RegulatoryTypeService {
    /**
     * Save a regulatoryType.
     *
     * @param regulatoryTypeDTO the entity to save.
     * @return the persisted entity.
     */
    RegulatoryTypeDTO save(RegulatoryTypeDTO regulatoryTypeDTO);

    /**
     * Updates a regulatoryType.
     *
     * @param regulatoryTypeDTO the entity to update.
     * @return the persisted entity.
     */
    RegulatoryTypeDTO update(RegulatoryTypeDTO regulatoryTypeDTO);

    /**
     * Partially updates a regulatoryType.
     *
     * @param regulatoryTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RegulatoryTypeDTO> partialUpdate(RegulatoryTypeDTO regulatoryTypeDTO);

    /**
     * Get all the regulatoryTypes with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RegulatoryTypeDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" regulatoryType.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RegulatoryTypeDTO> findOne(Long id);

    /**
     * Delete the "id" regulatoryType.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
