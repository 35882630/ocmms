package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.RfidReaderTerminalDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.RfidReaderTerminal}.
 */
public interface RfidReaderTerminalService {
    /**
     * Save a rfidReaderTerminal.
     *
     * @param rfidReaderTerminalDTO the entity to save.
     * @return the persisted entity.
     */
    RfidReaderTerminalDTO save(RfidReaderTerminalDTO rfidReaderTerminalDTO);

    /**
     * Updates a rfidReaderTerminal.
     *
     * @param rfidReaderTerminalDTO the entity to update.
     * @return the persisted entity.
     */
    RfidReaderTerminalDTO update(RfidReaderTerminalDTO rfidReaderTerminalDTO);

    /**
     * Partially updates a rfidReaderTerminal.
     *
     * @param rfidReaderTerminalDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RfidReaderTerminalDTO> partialUpdate(RfidReaderTerminalDTO rfidReaderTerminalDTO);

    /**
     * Get all the rfidReaderTerminals with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RfidReaderTerminalDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" rfidReaderTerminal.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RfidReaderTerminalDTO> findOne(Long id);

    /**
     * Delete the "id" rfidReaderTerminal.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
