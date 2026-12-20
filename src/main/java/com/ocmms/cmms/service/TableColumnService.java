package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.TableColumnDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.TableColumn}.
 */
public interface TableColumnService {
    /**
     * Save a tableColumn.
     *
     * @param tableColumnDTO the entity to save.
     * @return the persisted entity.
     */
    TableColumnDTO save(TableColumnDTO tableColumnDTO);

    /**
     * Updates a tableColumn.
     *
     * @param tableColumnDTO the entity to update.
     * @return the persisted entity.
     */
    TableColumnDTO update(TableColumnDTO tableColumnDTO);

    /**
     * Partially updates a tableColumn.
     *
     * @param tableColumnDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TableColumnDTO> partialUpdate(TableColumnDTO tableColumnDTO);

    /**
     * Get the "id" tableColumn.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TableColumnDTO> findOne(Long id);

    /**
     * Delete the "id" tableColumn.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
