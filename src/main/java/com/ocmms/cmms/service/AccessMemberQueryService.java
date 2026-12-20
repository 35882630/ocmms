package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.AccessMember;
import com.ocmms.cmms.repository.AccessMemberRepository;
import com.ocmms.cmms.service.criteria.AccessMemberCriteria;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import com.ocmms.cmms.service.mapper.AccessMemberMapper;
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
 * Service for executing complex queries for {@link AccessMember} entities in the database.
 * The main input is a {@link AccessMemberCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AccessMemberDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AccessMemberQueryService extends QueryService<AccessMember> {

    private static final Logger LOG = LoggerFactory.getLogger(AccessMemberQueryService.class);

    private final AccessMemberRepository accessMemberRepository;

    private final AccessMemberMapper accessMemberMapper;

    public AccessMemberQueryService(AccessMemberRepository accessMemberRepository, AccessMemberMapper accessMemberMapper) {
        this.accessMemberRepository = accessMemberRepository;
        this.accessMemberMapper = accessMemberMapper;
    }

    /**
     * Return a {@link Page} of {@link AccessMemberDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AccessMemberDTO> findByCriteria(AccessMemberCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AccessMember> specification = createSpecification(criteria);
        return accessMemberRepository.findAll(specification, page).map(accessMemberMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AccessMemberCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<AccessMember> specification = createSpecification(criteria);
        return accessMemberRepository.count(specification);
    }

    /**
     * Function to convert {@link AccessMemberCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AccessMember> createSpecification(AccessMemberCriteria criteria) {
        Specification<AccessMember> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), AccessMember_.id),
                    buildStringSpecification(criteria.getOrgIndexCode(), AccessMember_.orgIndexCode),
                    buildStringSpecification(criteria.getOrgName(), AccessMember_.orgName),
                    buildStringSpecification(criteria.getPersonId(), AccessMember_.personId),
                    buildStringSpecification(criteria.getPersonName(), AccessMember_.personName),
                    buildStringSpecification(criteria.getInAndOutType(), AccessMember_.inAndOutType),
                    buildRangeSpecification(criteria.getLastEventTime(), AccessMember_.lastEventTime),
                    buildStringSpecification(criteria.getCreatedBy(), AccessMember_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), AccessMember_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), AccessMember_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), AccessMember_.lastModifiedDate),
                    buildSpecification(criteria.getIsHost(), AccessMember_.isHost),
                    buildSpecification(criteria.getVisitorRegistrationId(), root ->
                        root.join(AccessMember_.visitorRegistrations, JoinType.LEFT).get(VisitorRegistration_.id)
                    )
                )
            );
        }
        return specification;
    }
}
