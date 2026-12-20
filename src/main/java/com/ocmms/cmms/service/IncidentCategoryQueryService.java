package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.IncidentCategory;
import com.ocmms.cmms.repository.IncidentCategoryRepository;
import com.ocmms.cmms.service.criteria.IncidentCategoryCriteria;
import com.ocmms.cmms.service.dto.IncidentCategoryDTO;
import com.ocmms.cmms.service.mapper.IncidentCategoryMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link IncidentCategory} entities in the database.
 * The main input is a {@link IncidentCategoryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link IncidentCategoryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class IncidentCategoryQueryService extends QueryService<IncidentCategory> {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentCategoryQueryService.class);

    private final IncidentCategoryRepository incidentCategoryRepository;

    private final IncidentCategoryMapper incidentCategoryMapper;

    public IncidentCategoryQueryService(
        IncidentCategoryRepository incidentCategoryRepository,
        IncidentCategoryMapper incidentCategoryMapper
    ) {
        this.incidentCategoryRepository = incidentCategoryRepository;
        this.incidentCategoryMapper = incidentCategoryMapper;
    }

    /**
     * Return a {@link Page} of {@link IncidentCategoryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<IncidentCategoryDTO> findByCriteria(IncidentCategoryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<IncidentCategory> specification = createSpecification(criteria);
        return incidentCategoryRepository.findAll(specification, page).map(incidentCategoryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(IncidentCategoryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<IncidentCategory> specification = createSpecification(criteria);
        return incidentCategoryRepository.count(specification);
    }

    /**
     * Function to convert {@link IncidentCategoryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<IncidentCategory> createSpecification(IncidentCategoryCriteria criteria) {
        Specification<IncidentCategory> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), IncidentCategory_.id),
                    buildStringSpecification(criteria.getCode(), IncidentCategory_.code),
                    buildStringSpecification(criteria.getDescription(), IncidentCategory_.description),
                    buildStringSpecification(criteria.getCreatedBy(), IncidentCategory_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), IncidentCategory_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), IncidentCategory_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), IncidentCategory_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
