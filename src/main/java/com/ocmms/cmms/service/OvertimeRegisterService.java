package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.OvertimeRegisterDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.OvertimeRegister}.
 */
public interface OvertimeRegisterService {
    /**
     * Save a overtimeRegister.
     *
     * @param overtimeRegisterDTO the entity to save.
     * @return the persisted entity.
     */
    OvertimeRegisterDTO save(OvertimeRegisterDTO overtimeRegisterDTO);

    /**
     * Updates a overtimeRegister.
     *
     * @param overtimeRegisterDTO the entity to update.
     * @return the persisted entity.
     */
    OvertimeRegisterDTO update(OvertimeRegisterDTO overtimeRegisterDTO);

    /**
     * Partially updates a overtimeRegister.
     *
     * @param overtimeRegisterDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<OvertimeRegisterDTO> partialUpdate(OvertimeRegisterDTO overtimeRegisterDTO);

    /**
     * Get all the overtimeRegisters with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<OvertimeRegisterDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" overtimeRegister.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<OvertimeRegisterDTO> findOne(Long id);

    /**
     * Delete the "id" overtimeRegister.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
