package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.VisitorRegistration;
import com.ocmms.cmms.repository.VisitorRegistrationRepository;
import com.ocmms.cmms.service.criteria.VisitorRegistrationCriteria;
import com.ocmms.cmms.service.dto.VisitorRegistrationDTO;
import com.ocmms.cmms.service.mapper.VisitorRegistrationMapper;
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
 * Service for executing complex queries for {@link VisitorRegistration} entities in the database.
 * The main input is a {@link VisitorRegistrationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link VisitorRegistrationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class VisitorRegistrationQueryService extends QueryService<VisitorRegistration> {

    private static final Logger LOG = LoggerFactory.getLogger(VisitorRegistrationQueryService.class);

    private final VisitorRegistrationRepository visitorRegistrationRepository;

    private final VisitorRegistrationMapper visitorRegistrationMapper;

    public VisitorRegistrationQueryService(
        VisitorRegistrationRepository visitorRegistrationRepository,
        VisitorRegistrationMapper visitorRegistrationMapper
    ) {
        this.visitorRegistrationRepository = visitorRegistrationRepository;
        this.visitorRegistrationMapper = visitorRegistrationMapper;
    }

    /**
     * Return a {@link Page} of {@link VisitorRegistrationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<VisitorRegistrationDTO> findByCriteria(VisitorRegistrationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<VisitorRegistration> specification = createSpecification(criteria);
        return visitorRegistrationRepository.findAll(specification, page).map(visitorRegistrationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(VisitorRegistrationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<VisitorRegistration> specification = createSpecification(criteria);
        return visitorRegistrationRepository.count(specification);
    }

    /**
     * Function to convert {@link VisitorRegistrationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<VisitorRegistration> createSpecification(VisitorRegistrationCriteria criteria) {
        Specification<VisitorRegistration> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(VisitorRegistration_.baggeNumber, JoinType.LEFT);
                root.fetch(VisitorRegistration_.host, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), VisitorRegistration_.id),
                    buildStringSpecification(criteria.getVisitorPhone(), VisitorRegistration_.visitorPhone),
                    buildStringSpecification(criteria.getVisitorName(), VisitorRegistration_.visitorName),
                    buildStringSpecification(criteria.getPurpose(), VisitorRegistration_.purpose),
                    buildStringSpecification(criteria.getCreatedBy(), VisitorRegistration_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), VisitorRegistration_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), VisitorRegistration_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), VisitorRegistration_.lastModifiedDate),
                    buildSpecification(criteria.getBaggeNumberId(), root ->
                        root.join(VisitorRegistration_.baggeNumber, JoinType.LEFT).get(AccessMember_.id)
                    ),
                    buildSpecification(criteria.getHostId(), root ->
                        root.join(VisitorRegistration_.host, JoinType.LEFT).get(AccessMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
