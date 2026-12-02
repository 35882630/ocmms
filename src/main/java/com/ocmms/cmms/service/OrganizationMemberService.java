package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.OrganizationMember}.
 */
public interface OrganizationMemberService {
    /**
     * Save a organizationMember.
     *
     * @param organizationMemberDTO the entity to save.
     * @return the persisted entity.
     */
    OrganizationMemberDTO save(OrganizationMemberDTO organizationMemberDTO);

    /**
     * Updates a organizationMember.
     *
     * @param organizationMemberDTO the entity to update.
     * @return the persisted entity.
     */
    OrganizationMemberDTO update(OrganizationMemberDTO organizationMemberDTO);

    /**
     * Partially updates a organizationMember.
     *
     * @param organizationMemberDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<OrganizationMemberDTO> partialUpdate(OrganizationMemberDTO organizationMemberDTO);

    /**
     * Get all the organizationMembers with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<OrganizationMemberDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" organizationMember.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<OrganizationMemberDTO> findOne(Long id);

    /**
     * Delete the "id" organizationMember.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
