package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.ProcessOrderDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.ProcessOrder}.
 */
public interface ProcessOrderService {
    /**
     * Save a processOrder.
     *
     * @param processOrderDTO the entity to save.
     * @return the persisted entity.
     */
    ProcessOrderDTO save(ProcessOrderDTO processOrderDTO);

    /**
     * Updates a processOrder.
     *
     * @param processOrderDTO the entity to update.
     * @return the persisted entity.
     */
    ProcessOrderDTO update(ProcessOrderDTO processOrderDTO);

    /**
     * Partially updates a processOrder.
     *
     * @param processOrderDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProcessOrderDTO> partialUpdate(ProcessOrderDTO processOrderDTO);

    /**
     * Get all the processOrders with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProcessOrderDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" processOrder.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProcessOrderDTO> findOne(Long id);

    /**
     * Delete the "id" processOrder.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
