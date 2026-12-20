package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProjectSummary;
import com.ocmms.cmms.repository.ProjectSummaryRepository;
import com.ocmms.cmms.service.criteria.ProjectSummaryCriteria;
import com.ocmms.cmms.service.dto.ProjectSummaryDTO;
import com.ocmms.cmms.service.mapper.ProjectSummaryMapper;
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
 * Service for executing complex queries for {@link ProjectSummary} entities in the database.
 * The main input is a {@link ProjectSummaryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProjectSummaryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProjectSummaryQueryService extends QueryService<ProjectSummary> {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectSummaryQueryService.class);

    private final ProjectSummaryRepository projectSummaryRepository;

    private final ProjectSummaryMapper projectSummaryMapper;

    public ProjectSummaryQueryService(ProjectSummaryRepository projectSummaryRepository, ProjectSummaryMapper projectSummaryMapper) {
        this.projectSummaryRepository = projectSummaryRepository;
        this.projectSummaryMapper = projectSummaryMapper;
    }

    /**
     * Return a {@link Page} of {@link ProjectSummaryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProjectSummaryDTO> findByCriteria(ProjectSummaryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProjectSummary> specification = createSpecification(criteria);
        return projectSummaryRepository.findAll(specification, page).map(projectSummaryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProjectSummaryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProjectSummary> specification = createSpecification(criteria);
        return projectSummaryRepository.count(specification);
    }

    /**
     * Function to convert {@link ProjectSummaryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProjectSummary> createSpecification(ProjectSummaryCriteria criteria) {
        Specification<ProjectSummary> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProjectSummary_.project, JoinType.LEFT);
                root.fetch(ProjectSummary_.reportedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProjectSummary_.id),
                    buildStringSpecification(criteria.getSummaryCode(), ProjectSummary_.summaryCode),
                    buildSpecification(criteria.getSummaryType(), ProjectSummary_.summaryType),
                    buildRangeSpecification(criteria.getPeriodStart(), ProjectSummary_.periodStart),
                    buildRangeSpecification(criteria.getPeriodEnd(), ProjectSummary_.periodEnd),
                    buildSpecification(criteria.getOverallStatus(), ProjectSummary_.overallStatus),
                    buildRangeSpecification(criteria.getFinalCost(), ProjectSummary_.finalCost),
                    buildRangeSpecification(criteria.getReportedAt(), ProjectSummary_.reportedAt),
                    buildStringSpecification(criteria.getCreatedBy(), ProjectSummary_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProjectSummary_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProjectSummary_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProjectSummary_.lastModifiedDate),
                    buildSpecification(criteria.getProjectId(), root -> root.join(ProjectSummary_.project, JoinType.LEFT).get(Project_.id)),
                    buildSpecification(criteria.getReportedById(), root ->
                        root.join(ProjectSummary_.reportedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
