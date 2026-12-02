package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.AccessMemberDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.AccessMember}.
 */
public interface AccessMemberService {
    /**
     * Save a accessMember.
     *
     * @param accessMemberDTO the entity to save.
     * @return the persisted entity.
     */
    AccessMemberDTO save(AccessMemberDTO accessMemberDTO);

    /**
     * Updates a accessMember.
     *
     * @param accessMemberDTO the entity to update.
     * @return the persisted entity.
     */
    AccessMemberDTO update(AccessMemberDTO accessMemberDTO);

    /**
     * Partially updates a accessMember.
     *
     * @param accessMemberDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AccessMemberDTO> partialUpdate(AccessMemberDTO accessMemberDTO);

    /**
     * Get the "id" accessMember.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AccessMemberDTO> findOne(Long id);

    /**
     * Delete the "id" accessMember.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
