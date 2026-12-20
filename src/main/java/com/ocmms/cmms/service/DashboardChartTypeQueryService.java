package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.DashboardChartType;
import com.ocmms.cmms.repository.DashboardChartTypeRepository;
import com.ocmms.cmms.service.criteria.DashboardChartTypeCriteria;
import com.ocmms.cmms.service.dto.DashboardChartTypeDTO;
import com.ocmms.cmms.service.mapper.DashboardChartTypeMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link DashboardChartType} entities in the database.
 * The main input is a {@link DashboardChartTypeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DashboardChartTypeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DashboardChartTypeQueryService extends QueryService<DashboardChartType> {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardChartTypeQueryService.class);

    private final DashboardChartTypeRepository dashboardChartTypeRepository;

    private final DashboardChartTypeMapper dashboardChartTypeMapper;

    public DashboardChartTypeQueryService(
        DashboardChartTypeRepository dashboardChartTypeRepository,
        DashboardChartTypeMapper dashboardChartTypeMapper
    ) {
        this.dashboardChartTypeRepository = dashboardChartTypeRepository;
        this.dashboardChartTypeMapper = dashboardChartTypeMapper;
    }

    /**
     * Return a {@link Page} of {@link DashboardChartTypeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DashboardChartTypeDTO> findByCriteria(DashboardChartTypeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DashboardChartType> specification = createSpecification(criteria);
        return dashboardChartTypeRepository.findAll(specification, page).map(dashboardChartTypeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DashboardChartTypeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DashboardChartType> specification = createSpecification(criteria);
        return dashboardChartTypeRepository.count(specification);
    }

    /**
     * Function to convert {@link DashboardChartTypeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DashboardChartType> createSpecification(DashboardChartTypeCriteria criteria) {
        Specification<DashboardChartType> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), DashboardChartType_.id),
                    buildStringSpecification(criteria.getCode(), DashboardChartType_.code),
                    buildStringSpecification(criteria.getDescription(), DashboardChartType_.description),
                    buildStringSpecification(criteria.getCreatedBy(), DashboardChartType_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), DashboardChartType_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), DashboardChartType_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), DashboardChartType_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
