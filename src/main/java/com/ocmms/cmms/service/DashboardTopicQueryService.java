package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.DashboardTopic;
import com.ocmms.cmms.repository.DashboardTopicRepository;
import com.ocmms.cmms.service.criteria.DashboardTopicCriteria;
import com.ocmms.cmms.service.dto.DashboardTopicDTO;
import com.ocmms.cmms.service.mapper.DashboardTopicMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link DashboardTopic} entities in the database.
 * The main input is a {@link DashboardTopicCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DashboardTopicDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DashboardTopicQueryService extends QueryService<DashboardTopic> {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardTopicQueryService.class);

    private final DashboardTopicRepository dashboardTopicRepository;

    private final DashboardTopicMapper dashboardTopicMapper;

    public DashboardTopicQueryService(DashboardTopicRepository dashboardTopicRepository, DashboardTopicMapper dashboardTopicMapper) {
        this.dashboardTopicRepository = dashboardTopicRepository;
        this.dashboardTopicMapper = dashboardTopicMapper;
    }

    /**
     * Return a {@link Page} of {@link DashboardTopicDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DashboardTopicDTO> findByCriteria(DashboardTopicCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DashboardTopic> specification = createSpecification(criteria);
        return dashboardTopicRepository.findAll(specification, page).map(dashboardTopicMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DashboardTopicCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DashboardTopic> specification = createSpecification(criteria);
        return dashboardTopicRepository.count(specification);
    }

    /**
     * Function to convert {@link DashboardTopicCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DashboardTopic> createSpecification(DashboardTopicCriteria criteria) {
        Specification<DashboardTopic> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), DashboardTopic_.id),
                    buildStringSpecification(criteria.getTitle(), DashboardTopic_.title),
                    buildStringSpecification(criteria.getDepartment(), DashboardTopic_.department),
                    buildStringSpecification(criteria.getDescription(), DashboardTopic_.description),
                    buildSpecification(criteria.getTopic(), DashboardTopic_.topic),
                    buildSpecification(criteria.getEnabled(), DashboardTopic_.enabled),
                    buildStringSpecification(criteria.getCronExpression(), DashboardTopic_.cronExpression),
                    buildStringSpecification(criteria.getCreatedBy(), DashboardTopic_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), DashboardTopic_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), DashboardTopic_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), DashboardTopic_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
