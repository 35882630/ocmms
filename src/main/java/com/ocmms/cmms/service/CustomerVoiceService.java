package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.CustomerVoiceDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.CustomerVoice}.
 */
public interface CustomerVoiceService {
    /**
     * Save a customerVoice.
     *
     * @param customerVoiceDTO the entity to save.
     * @return the persisted entity.
     */
    CustomerVoiceDTO save(CustomerVoiceDTO customerVoiceDTO);

    /**
     * Updates a customerVoice.
     *
     * @param customerVoiceDTO the entity to update.
     * @return the persisted entity.
     */
    CustomerVoiceDTO update(CustomerVoiceDTO customerVoiceDTO);

    /**
     * Partially updates a customerVoice.
     *
     * @param customerVoiceDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<CustomerVoiceDTO> partialUpdate(CustomerVoiceDTO customerVoiceDTO);

    /**
     * Get all the customerVoices with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CustomerVoiceDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" customerVoice.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<CustomerVoiceDTO> findOne(Long id);

    /**
     * Delete the "id" customerVoice.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
