package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.DashboardPeriodType;
import com.ocmms.cmms.repository.DashboardPeriodTypeRepository;
import com.ocmms.cmms.service.criteria.DashboardPeriodTypeCriteria;
import com.ocmms.cmms.service.dto.DashboardPeriodTypeDTO;
import com.ocmms.cmms.service.mapper.DashboardPeriodTypeMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link DashboardPeriodType} entities in the database.
 * The main input is a {@link DashboardPeriodTypeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DashboardPeriodTypeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DashboardPeriodTypeQueryService extends QueryService<DashboardPeriodType> {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardPeriodTypeQueryService.class);

    private final DashboardPeriodTypeRepository dashboardPeriodTypeRepository;

    private final DashboardPeriodTypeMapper dashboardPeriodTypeMapper;

    public DashboardPeriodTypeQueryService(
        DashboardPeriodTypeRepository dashboardPeriodTypeRepository,
        DashboardPeriodTypeMapper dashboardPeriodTypeMapper
    ) {
        this.dashboardPeriodTypeRepository = dashboardPeriodTypeRepository;
        this.dashboardPeriodTypeMapper = dashboardPeriodTypeMapper;
    }

    /**
     * Return a {@link Page} of {@link DashboardPeriodTypeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DashboardPeriodTypeDTO> findByCriteria(DashboardPeriodTypeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DashboardPeriodType> specification = createSpecification(criteria);
        return dashboardPeriodTypeRepository.findAll(specification, page).map(dashboardPeriodTypeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DashboardPeriodTypeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DashboardPeriodType> specification = createSpecification(criteria);
        return dashboardPeriodTypeRepository.count(specification);
    }

    /**
     * Function to convert {@link DashboardPeriodTypeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DashboardPeriodType> createSpecification(DashboardPeriodTypeCriteria criteria) {
        Specification<DashboardPeriodType> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), DashboardPeriodType_.id),
                    buildStringSpecification(criteria.getCode(), DashboardPeriodType_.code),
                    buildStringSpecification(criteria.getDescription(), DashboardPeriodType_.description),
                    buildStringSpecification(criteria.getCreatedBy(), DashboardPeriodType_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), DashboardPeriodType_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), DashboardPeriodType_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), DashboardPeriodType_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
