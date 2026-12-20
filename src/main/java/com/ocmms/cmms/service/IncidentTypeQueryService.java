package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.IncidentType;
import com.ocmms.cmms.repository.IncidentTypeRepository;
import com.ocmms.cmms.service.criteria.IncidentTypeCriteria;
import com.ocmms.cmms.service.dto.IncidentTypeDTO;
import com.ocmms.cmms.service.mapper.IncidentTypeMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link IncidentType} entities in the database.
 * The main input is a {@link IncidentTypeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link IncidentTypeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class IncidentTypeQueryService extends QueryService<IncidentType> {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentTypeQueryService.class);

    private final IncidentTypeRepository incidentTypeRepository;

    private final IncidentTypeMapper incidentTypeMapper;

    public IncidentTypeQueryService(IncidentTypeRepository incidentTypeRepository, IncidentTypeMapper incidentTypeMapper) {
        this.incidentTypeRepository = incidentTypeRepository;
        this.incidentTypeMapper = incidentTypeMapper;
    }

    /**
     * Return a {@link Page} of {@link IncidentTypeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<IncidentTypeDTO> findByCriteria(IncidentTypeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<IncidentType> specification = createSpecification(criteria);
        return incidentTypeRepository.findAll(specification, page).map(incidentTypeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(IncidentTypeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<IncidentType> specification = createSpecification(criteria);
        return incidentTypeRepository.count(specification);
    }

    /**
     * Function to convert {@link IncidentTypeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<IncidentType> createSpecification(IncidentTypeCriteria criteria) {
        Specification<IncidentType> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), IncidentType_.id),
                    buildStringSpecification(criteria.getCode(), IncidentType_.code),
                    buildStringSpecification(criteria.getDescription(), IncidentType_.description),
                    buildStringSpecification(criteria.getCreatedBy(), IncidentType_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), IncidentType_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), IncidentType_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), IncidentType_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
