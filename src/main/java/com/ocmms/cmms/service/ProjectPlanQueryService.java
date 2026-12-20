package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProjectPlan;
import com.ocmms.cmms.repository.ProjectPlanRepository;
import com.ocmms.cmms.service.criteria.ProjectPlanCriteria;
import com.ocmms.cmms.service.dto.ProjectPlanDTO;
import com.ocmms.cmms.service.mapper.ProjectPlanMapper;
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
 * Service for executing complex queries for {@link ProjectPlan} entities in the database.
 * The main input is a {@link ProjectPlanCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProjectPlanDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProjectPlanQueryService extends QueryService<ProjectPlan> {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectPlanQueryService.class);

    private final ProjectPlanRepository projectPlanRepository;

    private final ProjectPlanMapper projectPlanMapper;

    public ProjectPlanQueryService(ProjectPlanRepository projectPlanRepository, ProjectPlanMapper projectPlanMapper) {
        this.projectPlanRepository = projectPlanRepository;
        this.projectPlanMapper = projectPlanMapper;
    }

    /**
     * Return a {@link Page} of {@link ProjectPlanDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProjectPlanDTO> findByCriteria(ProjectPlanCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProjectPlan> specification = createSpecification(criteria);
        return projectPlanRepository.findAll(specification, page).map(projectPlanMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProjectPlanCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProjectPlan> specification = createSpecification(criteria);
        return projectPlanRepository.count(specification);
    }

    /**
     * Function to convert {@link ProjectPlanCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProjectPlan> createSpecification(ProjectPlanCriteria criteria) {
        Specification<ProjectPlan> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProjectPlan_.project, JoinType.LEFT);
                root.fetch(ProjectPlan_.approvedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProjectPlan_.id),
                    buildStringSpecification(criteria.getPlanCode(), ProjectPlan_.planCode),
                    buildRangeSpecification(criteria.getVersionNumber(), ProjectPlan_.versionNumber),
                    buildSpecification(criteria.getPlanType(), ProjectPlan_.planType),
                    buildSpecification(criteria.getStatus(), ProjectPlan_.status),
                    buildRangeSpecification(criteria.getPlannedStart(), ProjectPlan_.plannedStart),
                    buildRangeSpecification(criteria.getPlannedFinish(), ProjectPlan_.plannedFinish),
                    buildRangeSpecification(criteria.getBaselineStart(), ProjectPlan_.baselineStart),
                    buildRangeSpecification(criteria.getBaselineFinish(), ProjectPlan_.baselineFinish),
                    buildRangeSpecification(criteria.getBudgetBaseline(), ProjectPlan_.budgetBaseline),
                    buildRangeSpecification(criteria.getApprovedAt(), ProjectPlan_.approvedAt),
                    buildStringSpecification(criteria.getChangeSummary(), ProjectPlan_.changeSummary),
                    buildStringSpecification(criteria.getCreatedBy(), ProjectPlan_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProjectPlan_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProjectPlan_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProjectPlan_.lastModifiedDate),
                    buildSpecification(criteria.getProjectId(), root -> root.join(ProjectPlan_.project, JoinType.LEFT).get(Project_.id)),
                    buildSpecification(criteria.getApprovedById(), root ->
                        root.join(ProjectPlan_.approvedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
