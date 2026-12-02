package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.SolarFaultDiagnosisDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.SolarFaultDiagnosis}.
 */
public interface SolarFaultDiagnosisService {
    /**
     * Save a solarFaultDiagnosis.
     *
     * @param solarFaultDiagnosisDTO the entity to save.
     * @return the persisted entity.
     */
    SolarFaultDiagnosisDTO save(SolarFaultDiagnosisDTO solarFaultDiagnosisDTO);

    /**
     * Updates a solarFaultDiagnosis.
     *
     * @param solarFaultDiagnosisDTO the entity to update.
     * @return the persisted entity.
     */
    SolarFaultDiagnosisDTO update(SolarFaultDiagnosisDTO solarFaultDiagnosisDTO);

    /**
     * Partially updates a solarFaultDiagnosis.
     *
     * @param solarFaultDiagnosisDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SolarFaultDiagnosisDTO> partialUpdate(SolarFaultDiagnosisDTO solarFaultDiagnosisDTO);

    /**
     * Get all the solarFaultDiagnoses with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SolarFaultDiagnosisDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" solarFaultDiagnosis.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SolarFaultDiagnosisDTO> findOne(Long id);

    /**
     * Delete the "id" solarFaultDiagnosis.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
