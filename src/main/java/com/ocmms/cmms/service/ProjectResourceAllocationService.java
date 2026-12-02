package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProjectResourceAllocationDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProjectResourceAllocation}.
 */
public interface ProjectResourceAllocationService {
    /**
     * Save a projectResourceAllocation.
     *
     * @param projectResourceAllocationDTO the entity to save.
     * @return the persisted entity.
     */
    ProjectResourceAllocationDTO save(ProjectResourceAllocationDTO projectResourceAllocationDTO);

    /**
     * Updates a projectResourceAllocation.
     *
     * @param projectResourceAllocationDTO the entity to update.
     * @return the persisted entity.
     */
    ProjectResourceAllocationDTO update(ProjectResourceAllocationDTO projectResourceAllocationDTO);

    /**
     * Partially updates a projectResourceAllocation.
     *
     * @param projectResourceAllocationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProjectResourceAllocationDTO> partialUpdate(ProjectResourceAllocationDTO projectResourceAllocationDTO);

    /**
     * Get all the projectResourceAllocations with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProjectResourceAllocationDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" projectResourceAllocation.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProjectResourceAllocationDTO> findOne(Long id);

    /**
     * Delete the "id" projectResourceAllocation.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
