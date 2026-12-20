package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.IncidentSeverity;
import com.ocmms.cmms.repository.IncidentSeverityRepository;
import com.ocmms.cmms.service.criteria.IncidentSeverityCriteria;
import com.ocmms.cmms.service.dto.IncidentSeverityDTO;
import com.ocmms.cmms.service.mapper.IncidentSeverityMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link IncidentSeverity} entities in the database.
 * The main input is a {@link IncidentSeverityCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link IncidentSeverityDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class IncidentSeverityQueryService extends QueryService<IncidentSeverity> {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentSeverityQueryService.class);

    private final IncidentSeverityRepository incidentSeverityRepository;

    private final IncidentSeverityMapper incidentSeverityMapper;

    public IncidentSeverityQueryService(
        IncidentSeverityRepository incidentSeverityRepository,
        IncidentSeverityMapper incidentSeverityMapper
    ) {
        this.incidentSeverityRepository = incidentSeverityRepository;
        this.incidentSeverityMapper = incidentSeverityMapper;
    }

    /**
     * Return a {@link Page} of {@link IncidentSeverityDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<IncidentSeverityDTO> findByCriteria(IncidentSeverityCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<IncidentSeverity> specification = createSpecification(criteria);
        return incidentSeverityRepository.findAll(specification, page).map(incidentSeverityMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(IncidentSeverityCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<IncidentSeverity> specification = createSpecification(criteria);
        return incidentSeverityRepository.count(specification);
    }

    /**
     * Function to convert {@link IncidentSeverityCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<IncidentSeverity> createSpecification(IncidentSeverityCriteria criteria) {
        Specification<IncidentSeverity> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), IncidentSeverity_.id),
                    buildStringSpecification(criteria.getCode(), IncidentSeverity_.code),
                    buildStringSpecification(criteria.getDescription(), IncidentSeverity_.description),
                    buildStringSpecification(criteria.getCreatedBy(), IncidentSeverity_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), IncidentSeverity_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), IncidentSeverity_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), IncidentSeverity_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
