package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ShiftAssignmentDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ShiftAssignment}.
 */
public interface ShiftAssignmentService {
    /**
     * Save a shiftAssignment.
     *
     * @param shiftAssignmentDTO the entity to save.
     * @return the persisted entity.
     */
    ShiftAssignmentDTO save(ShiftAssignmentDTO shiftAssignmentDTO);

    /**
     * Updates a shiftAssignment.
     *
     * @param shiftAssignmentDTO the entity to update.
     * @return the persisted entity.
     */
    ShiftAssignmentDTO update(ShiftAssignmentDTO shiftAssignmentDTO);

    /**
     * Partially updates a shiftAssignment.
     *
     * @param shiftAssignmentDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ShiftAssignmentDTO> partialUpdate(ShiftAssignmentDTO shiftAssignmentDTO);

    /**
     * Get all the shiftAssignments with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ShiftAssignmentDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" shiftAssignment.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ShiftAssignmentDTO> findOne(Long id);

    /**
     * Delete the "id" shiftAssignment.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
