package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.repository.DashboardSubTopicRepository;
import com.ocmms.cmms.service.criteria.DashboardSubTopicCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.mapper.DashboardSubTopicMapper;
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
 * Service for executing complex queries for {@link DashboardSubTopic} entities in the database.
 * The main input is a {@link DashboardSubTopicCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DashboardSubTopicDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DashboardSubTopicQueryService extends QueryService<DashboardSubTopic> {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardSubTopicQueryService.class);

    private final DashboardSubTopicRepository dashboardSubTopicRepository;

    private final DashboardSubTopicMapper dashboardSubTopicMapper;

    public DashboardSubTopicQueryService(
        DashboardSubTopicRepository dashboardSubTopicRepository,
        DashboardSubTopicMapper dashboardSubTopicMapper
    ) {
        this.dashboardSubTopicRepository = dashboardSubTopicRepository;
        this.dashboardSubTopicMapper = dashboardSubTopicMapper;
    }

    /**
     * Return a {@link Page} of {@link DashboardSubTopicDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DashboardSubTopicDTO> findByCriteria(DashboardSubTopicCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DashboardSubTopic> specification = createSpecification(criteria);
        return dashboardSubTopicRepository.findAll(specification, page).map(dashboardSubTopicMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DashboardSubTopicCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DashboardSubTopic> specification = createSpecification(criteria);
        return dashboardSubTopicRepository.count(specification);
    }

    /**
     * Function to convert {@link DashboardSubTopicCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DashboardSubTopic> createSpecification(DashboardSubTopicCriteria criteria) {
        Specification<DashboardSubTopic> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(DashboardSubTopic_.dashboardTopic, JoinType.LEFT);
                root.fetch(DashboardSubTopic_.owner, JoinType.LEFT);
                root.fetch(DashboardSubTopic_.otTagName, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), DashboardSubTopic_.id),
                    buildStringSpecification(criteria.getDepartment(), DashboardSubTopic_.department),
                    buildStringSpecification(criteria.getTitle(), DashboardSubTopic_.title),
                    buildStringSpecification(criteria.getSubTopic(), DashboardSubTopic_.subTopic),
                    buildStringSpecification(criteria.getDescription(), DashboardSubTopic_.description),
                    buildRangeSpecification(criteria.getSequence(), DashboardSubTopic_.sequence),
                    buildRangeSpecification(criteria.getPeriodCount(), DashboardSubTopic_.periodCount),
                    buildStringSpecification(criteria.getUom(), DashboardSubTopic_.uom),
                    buildStringSpecification(criteria.getFormat(), DashboardSubTopic_.format),
                    buildStringSpecification(criteria.getLegend(), DashboardSubTopic_.legend),
                    buildSpecification(criteria.getEnabled(), DashboardSubTopic_.enabled),
                    buildStringSpecification(criteria.getServiceClass(), DashboardSubTopic_.serviceClass),
                    buildSpecification(criteria.getPeriodType(), DashboardSubTopic_.periodType),
                    buildSpecification(criteria.getChartType(), DashboardSubTopic_.chartType),
                    buildStringSpecification(criteria.getCreatedBy(), DashboardSubTopic_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), DashboardSubTopic_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), DashboardSubTopic_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), DashboardSubTopic_.lastModifiedDate),
                    buildSpecification(criteria.getDashboardTopicId(), root ->
                        root.join(DashboardSubTopic_.dashboardTopic, JoinType.LEFT).get(DashboardTopic_.id)
                    ),
                    buildSpecification(criteria.getOwnerId(), root ->
                        root.join(DashboardSubTopic_.owner, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getOtTagNameId(), root ->
                        root.join(DashboardSubTopic_.otTagName, JoinType.LEFT).get(OtTagConfiguration_.id)
                    )
                )
            );
        }
        return specification;
    }
}
