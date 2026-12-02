package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.WorkPermitDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.WorkPermit}.
 */
public interface WorkPermitService {
    /**
     * Save a workPermit.
     *
     * @param workPermitDTO the entity to save.
     * @return the persisted entity.
     */
    WorkPermitDTO save(WorkPermitDTO workPermitDTO);

    /**
     * Updates a workPermit.
     *
     * @param workPermitDTO the entity to update.
     * @return the persisted entity.
     */
    WorkPermitDTO update(WorkPermitDTO workPermitDTO);

    /**
     * Partially updates a workPermit.
     *
     * @param workPermitDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<WorkPermitDTO> partialUpdate(WorkPermitDTO workPermitDTO);

    /**
     * Get all the workPermits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WorkPermitDTO> findAll(Pageable pageable);

    /**
     * Get all the WorkPermitDTO where HotWorkPermit is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<WorkPermitDTO> findAllWhereHotWorkPermitIsNull();
    /**
     * Get all the WorkPermitDTO where ConfinedSpacePermit is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<WorkPermitDTO> findAllWhereConfinedSpacePermitIsNull();
    /**
     * Get all the WorkPermitDTO where WorkAtHeightPermit is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<WorkPermitDTO> findAllWhereWorkAtHeightPermitIsNull();
    /**
     * Get all the WorkPermitDTO where ElectricalWorkPermit is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<WorkPermitDTO> findAllWhereElectricalWorkPermitIsNull();
    /**
     * Get all the WorkPermitDTO where ExcavationPermit is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<WorkPermitDTO> findAllWhereExcavationPermitIsNull();
    /**
     * Get all the WorkPermitDTO where LowTemperatureWorkPermit is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<WorkPermitDTO> findAllWhereLowTemperatureWorkPermitIsNull();
    /**
     * Get all the WorkPermitDTO where RadiationWorkPermit is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<WorkPermitDTO> findAllWhereRadiationWorkPermitIsNull();
    /**
     * Get all the WorkPermitDTO where LiftingWorkPermit is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<WorkPermitDTO> findAllWhereLiftingWorkPermitIsNull();

    /**
     * Get all the workPermits with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<WorkPermitDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" workPermit.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<WorkPermitDTO> findOne(Long id);

    /**
     * Delete the "id" workPermit.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
