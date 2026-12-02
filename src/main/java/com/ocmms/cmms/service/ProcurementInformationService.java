package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProcurementInformation}.
 */
public interface ProcurementInformationService {
    /**
     * Save a procurementInformation.
     *
     * @param procurementInformationDTO the entity to save.
     * @return the persisted entity.
     */
    ProcurementInformationDTO save(ProcurementInformationDTO procurementInformationDTO);

    /**
     * Updates a procurementInformation.
     *
     * @param procurementInformationDTO the entity to update.
     * @return the persisted entity.
     */
    ProcurementInformationDTO update(ProcurementInformationDTO procurementInformationDTO);

    /**
     * Partially updates a procurementInformation.
     *
     * @param procurementInformationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProcurementInformationDTO> partialUpdate(ProcurementInformationDTO procurementInformationDTO);

    /**
     * Get all the procurementInformations with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProcurementInformationDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" procurementInformation.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProcurementInformationDTO> findOne(Long id);

    /**
     * Delete the "id" procurementInformation.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
