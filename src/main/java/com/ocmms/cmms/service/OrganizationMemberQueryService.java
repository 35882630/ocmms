package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.repository.OrganizationMemberRepository;
import com.ocmms.cmms.service.criteria.OrganizationMemberCriteria;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.mapper.OrganizationMemberMapper;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link OrganizationMember} entities in the database.
 * The main input is a {@link OrganizationMemberCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link OrganizationMemberDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class OrganizationMemberQueryService extends QueryService<OrganizationMember> {

    private static final Logger LOG = LoggerFactory.getLogger(OrganizationMemberQueryService.class);

    private final OrganizationMemberRepository organizationMemberRepository;

    private final OrganizationMemberMapper organizationMemberMapper;

    public OrganizationMemberQueryService(
        OrganizationMemberRepository organizationMemberRepository,
        OrganizationMemberMapper organizationMemberMapper
    ) {
        this.organizationMemberRepository = organizationMemberRepository;
        this.organizationMemberMapper = organizationMemberMapper;
    }

    /**
     * Return a {@link Page} of {@link OrganizationMemberDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<OrganizationMemberDTO> findByCriteria(OrganizationMemberCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<OrganizationMember> specification = createSpecification(criteria);
        return organizationMemberRepository.findAll(specification, page).map(organizationMemberMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(OrganizationMemberCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<OrganizationMember> specification = createSpecification(criteria);
        return organizationMemberRepository.count(specification);
    }

    /**
     * Function to convert {@link OrganizationMemberCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<OrganizationMember> createSpecification(OrganizationMemberCriteria criteria) {
        Specification<OrganizationMember> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(OrganizationMember_.user, JoinType.LEFT);
                root.fetch(OrganizationMember_.organization, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), OrganizationMember_.id),
                    buildStringSpecification(criteria.getPersonId(), OrganizationMember_.personId),
                    buildStringSpecification(criteria.getDepartment(), OrganizationMember_.department),
                    buildStringSpecification(criteria.getFullName(), OrganizationMember_.fullName),
                    buildStringSpecification(criteria.getPhone(), OrganizationMember_.phone),
                    buildRangeSpecification(criteria.getEnrollmentDate(), OrganizationMember_.enrollmentDate),
                    buildRangeSpecification(criteria.getResignationDate(), OrganizationMember_.resignationDate),
                    buildStringSpecification(criteria.getMemo(), OrganizationMember_.memo),
                    buildSpecification(criteria.getMemberType(), OrganizationMember_.memberType),
                    buildStringSpecification(criteria.getCreatedBy(), OrganizationMember_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), OrganizationMember_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), OrganizationMember_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), OrganizationMember_.lastModifiedDate),
                    buildSpecification(criteria.getUserId(), root -> root.join(OrganizationMember_.user, JoinType.LEFT).get(User_.id)),
                    buildSpecification(criteria.getOrganizationId(), root ->
                        root.join(OrganizationMember_.organization, JoinType.LEFT).get(Organization_.id)
                    )
                )
            );
        }
        return specification;
    }
}
