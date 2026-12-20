package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.VisitorRegistrationDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.VisitorRegistration}.
 */
public interface VisitorRegistrationService {
    /**
     * Save a visitorRegistration.
     *
     * @param visitorRegistrationDTO the entity to save.
     * @return the persisted entity.
     */
    VisitorRegistrationDTO save(VisitorRegistrationDTO visitorRegistrationDTO);

    /**
     * Updates a visitorRegistration.
     *
     * @param visitorRegistrationDTO the entity to update.
     * @return the persisted entity.
     */
    VisitorRegistrationDTO update(VisitorRegistrationDTO visitorRegistrationDTO);

    /**
     * Partially updates a visitorRegistration.
     *
     * @param visitorRegistrationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<VisitorRegistrationDTO> partialUpdate(VisitorRegistrationDTO visitorRegistrationDTO);

    /**
     * Get all the visitorRegistrations with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<VisitorRegistrationDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" visitorRegistration.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<VisitorRegistrationDTO> findOne(Long id);

    /**
     * Delete the "id" visitorRegistration.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
