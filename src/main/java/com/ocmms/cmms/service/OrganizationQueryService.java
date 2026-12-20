package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.repository.OrganizationRepository;
import com.ocmms.cmms.service.criteria.OrganizationCriteria;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.mapper.OrganizationMapper;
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
 * Service for executing complex queries for {@link Organization} entities in the database.
 * The main input is a {@link OrganizationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link OrganizationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class OrganizationQueryService extends QueryService<Organization> {

    private static final Logger LOG = LoggerFactory.getLogger(OrganizationQueryService.class);

    private final OrganizationRepository organizationRepository;

    private final OrganizationMapper organizationMapper;

    public OrganizationQueryService(OrganizationRepository organizationRepository, OrganizationMapper organizationMapper) {
        this.organizationRepository = organizationRepository;
        this.organizationMapper = organizationMapper;
    }

    /**
     * Return a {@link Page} of {@link OrganizationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<OrganizationDTO> findByCriteria(OrganizationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Organization> specification = createSpecification(criteria);
        return organizationRepository.findAll(specification, page).map(organizationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(OrganizationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Organization> specification = createSpecification(criteria);
        return organizationRepository.count(specification);
    }

    /**
     * Function to convert {@link OrganizationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Organization> createSpecification(OrganizationCriteria criteria) {
        Specification<Organization> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(Organization_.parentOrganization, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), Organization_.id),
                    buildStringSpecification(criteria.getCode(), Organization_.code),
                    buildStringSpecification(criteria.getOrgName(), Organization_.orgName),
                    buildStringSpecification(criteria.getAddress(), Organization_.address),
                    buildStringSpecification(criteria.getPhone(), Organization_.phone),
                    buildStringSpecification(criteria.getMail(), Organization_.mail),
                    buildSpecification(criteria.getIsSubOrg(), Organization_.isSubOrg),
                    buildSpecification(criteria.getDisabled(), Organization_.disabled),
                    buildSpecification(criteria.getOrganizationLevel(), Organization_.organizationLevel),
                    buildSpecification(criteria.getOrganizationType(), Organization_.organizationType),
                    buildSpecification(criteria.getRoot(), Organization_.root),
                    buildStringSpecification(criteria.getCreatedBy(), Organization_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), Organization_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), Organization_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), Organization_.lastModifiedDate),
                    buildSpecification(criteria.getParentOrganizationId(), root ->
                        root.join(Organization_.parentOrganization, JoinType.LEFT).get(Organization_.id)
                    ),
                    buildSpecification(criteria.getChildOrganizationsId(), root ->
                        root.join(Organization_.childOrganizationses, JoinType.LEFT).get(Organization_.id)
                    )
                )
            );
        }
        return specification;
    }
}
