package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.LotoGeneralInformationDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.LotoGeneralInformation}.
 */
public interface LotoGeneralInformationService {
    /**
     * Save a lotoGeneralInformation.
     *
     * @param lotoGeneralInformationDTO the entity to save.
     * @return the persisted entity.
     */
    LotoGeneralInformationDTO save(LotoGeneralInformationDTO lotoGeneralInformationDTO);

    /**
     * Updates a lotoGeneralInformation.
     *
     * @param lotoGeneralInformationDTO the entity to update.
     * @return the persisted entity.
     */
    LotoGeneralInformationDTO update(LotoGeneralInformationDTO lotoGeneralInformationDTO);

    /**
     * Partially updates a lotoGeneralInformation.
     *
     * @param lotoGeneralInformationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<LotoGeneralInformationDTO> partialUpdate(LotoGeneralInformationDTO lotoGeneralInformationDTO);

    /**
     * Get the "id" lotoGeneralInformation.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<LotoGeneralInformationDTO> findOne(Long id);

    /**
     * Delete the "id" lotoGeneralInformation.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
