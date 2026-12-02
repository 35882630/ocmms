package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.LotoLabelInformationDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.LotoLabelInformation}.
 */
public interface LotoLabelInformationService {
    /**
     * Save a lotoLabelInformation.
     *
     * @param lotoLabelInformationDTO the entity to save.
     * @return the persisted entity.
     */
    LotoLabelInformationDTO save(LotoLabelInformationDTO lotoLabelInformationDTO);

    /**
     * Updates a lotoLabelInformation.
     *
     * @param lotoLabelInformationDTO the entity to update.
     * @return the persisted entity.
     */
    LotoLabelInformationDTO update(LotoLabelInformationDTO lotoLabelInformationDTO);

    /**
     * Partially updates a lotoLabelInformation.
     *
     * @param lotoLabelInformationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<LotoLabelInformationDTO> partialUpdate(LotoLabelInformationDTO lotoLabelInformationDTO);

    /**
     * Get all the lotoLabelInformations with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<LotoLabelInformationDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" lotoLabelInformation.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<LotoLabelInformationDTO> findOne(Long id);

    /**
     * Delete the "id" lotoLabelInformation.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
