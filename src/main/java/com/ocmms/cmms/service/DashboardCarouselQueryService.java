package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.DashboardCarousel;
import com.ocmms.cmms.repository.DashboardCarouselRepository;
import com.ocmms.cmms.service.criteria.DashboardCarouselCriteria;
import com.ocmms.cmms.service.dto.DashboardCarouselDTO;
import com.ocmms.cmms.service.mapper.DashboardCarouselMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link DashboardCarousel} entities in the database.
 * The main input is a {@link DashboardCarouselCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DashboardCarouselDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DashboardCarouselQueryService extends QueryService<DashboardCarousel> {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardCarouselQueryService.class);

    private final DashboardCarouselRepository dashboardCarouselRepository;

    private final DashboardCarouselMapper dashboardCarouselMapper;

    public DashboardCarouselQueryService(
        DashboardCarouselRepository dashboardCarouselRepository,
        DashboardCarouselMapper dashboardCarouselMapper
    ) {
        this.dashboardCarouselRepository = dashboardCarouselRepository;
        this.dashboardCarouselMapper = dashboardCarouselMapper;
    }

    /**
     * Return a {@link Page} of {@link DashboardCarouselDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DashboardCarouselDTO> findByCriteria(DashboardCarouselCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DashboardCarousel> specification = createSpecification(criteria);
        return dashboardCarouselRepository.findAll(specification, page).map(dashboardCarouselMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DashboardCarouselCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DashboardCarousel> specification = createSpecification(criteria);
        return dashboardCarouselRepository.count(specification);
    }

    /**
     * Function to convert {@link DashboardCarouselCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DashboardCarousel> createSpecification(DashboardCarouselCriteria criteria) {
        Specification<DashboardCarousel> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), DashboardCarousel_.id),
                    buildRangeSpecification(criteria.getIntervalSeconds(), DashboardCarousel_.intervalSeconds),
                    buildRangeSpecification(criteria.getItemOrder(), DashboardCarousel_.itemOrder),
                    buildStringSpecification(criteria.getRoute(), DashboardCarousel_.route),
                    buildStringSpecification(criteria.getCronExpression(), DashboardCarousel_.cronExpression),
                    buildStringSpecification(criteria.getCreatedBy(), DashboardCarousel_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), DashboardCarousel_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), DashboardCarousel_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), DashboardCarousel_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
