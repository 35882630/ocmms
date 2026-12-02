package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ReportDefineDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ReportDefine}.
 */
public interface ReportDefineService {
    /**
     * Save a reportDefine.
     *
     * @param reportDefineDTO the entity to save.
     * @return the persisted entity.
     */
    ReportDefineDTO save(ReportDefineDTO reportDefineDTO);

    /**
     * Updates a reportDefine.
     *
     * @param reportDefineDTO the entity to update.
     * @return the persisted entity.
     */
    ReportDefineDTO update(ReportDefineDTO reportDefineDTO);

    /**
     * Partially updates a reportDefine.
     *
     * @param reportDefineDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ReportDefineDTO> partialUpdate(ReportDefineDTO reportDefineDTO);

    /**
     * Get the "id" reportDefine.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ReportDefineDTO> findOne(Long id);

    /**
     * Delete the "id" reportDefine.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
