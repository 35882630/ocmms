package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.repository.ProjectTaskRepository;
import com.ocmms.cmms.service.criteria.ProjectTaskCriteria;
import com.ocmms.cmms.service.dto.ProjectTaskDTO;
import com.ocmms.cmms.service.mapper.ProjectTaskMapper;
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
 * Service for executing complex queries for {@link ProjectTask} entities in the database.
 * The main input is a {@link ProjectTaskCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProjectTaskDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProjectTaskQueryService extends QueryService<ProjectTask> {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectTaskQueryService.class);

    private final ProjectTaskRepository projectTaskRepository;

    private final ProjectTaskMapper projectTaskMapper;

    public ProjectTaskQueryService(ProjectTaskRepository projectTaskRepository, ProjectTaskMapper projectTaskMapper) {
        this.projectTaskRepository = projectTaskRepository;
        this.projectTaskMapper = projectTaskMapper;
    }

    /**
     * Return a {@link Page} of {@link ProjectTaskDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProjectTaskDTO> findByCriteria(ProjectTaskCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProjectTask> specification = createSpecification(criteria);
        return projectTaskRepository.findAll(specification, page).map(projectTaskMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProjectTaskCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProjectTask> specification = createSpecification(criteria);
        return projectTaskRepository.count(specification);
    }

    /**
     * Function to convert {@link ProjectTaskCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProjectTask> createSpecification(ProjectTaskCriteria criteria) {
        Specification<ProjectTask> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProjectTask_.project, JoinType.LEFT);
                root.fetch(ProjectTask_.plan, JoinType.LEFT);
                root.fetch(ProjectTask_.parent, JoinType.LEFT);
                root.fetch(ProjectTask_.assignee, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProjectTask_.id),
                    buildStringSpecification(criteria.getTaskCode(), ProjectTask_.taskCode),
                    buildStringSpecification(criteria.getWbsCode(), ProjectTask_.wbsCode),
                    buildStringSpecification(criteria.getName(), ProjectTask_.name),
                    buildSpecification(criteria.getTaskType(), ProjectTask_.taskType),
                    buildSpecification(criteria.getStatus(), ProjectTask_.status),
                    buildSpecification(criteria.getPriority(), ProjectTask_.priority),
                    buildRangeSpecification(criteria.getSortOrder(), ProjectTask_.sortOrder),
                    buildRangeSpecification(criteria.getPlannedStart(), ProjectTask_.plannedStart),
                    buildRangeSpecification(criteria.getPlannedFinish(), ProjectTask_.plannedFinish),
                    buildRangeSpecification(criteria.getBaselineStart(), ProjectTask_.baselineStart),
                    buildRangeSpecification(criteria.getBaselineFinish(), ProjectTask_.baselineFinish),
                    buildRangeSpecification(criteria.getActualStart(), ProjectTask_.actualStart),
                    buildRangeSpecification(criteria.getActualFinish(), ProjectTask_.actualFinish),
                    buildRangeSpecification(criteria.getProgressPct(), ProjectTask_.progressPct),
                    buildRangeSpecification(criteria.getEstimatedHours(), ProjectTask_.estimatedHours),
                    buildRangeSpecification(criteria.getActualHours(), ProjectTask_.actualHours),
                    buildRangeSpecification(criteria.getPlannedCost(), ProjectTask_.plannedCost),
                    buildRangeSpecification(criteria.getActualCost(), ProjectTask_.actualCost),
                    buildStringSpecification(criteria.getCreatedBy(), ProjectTask_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProjectTask_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProjectTask_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProjectTask_.lastModifiedDate),
                    buildSpecification(criteria.getProjectId(), root -> root.join(ProjectTask_.project, JoinType.LEFT).get(Project_.id)),
                    buildSpecification(criteria.getPlanId(), root -> root.join(ProjectTask_.plan, JoinType.LEFT).get(ProjectPlan_.id)),
                    buildSpecification(criteria.getParentId(), root -> root.join(ProjectTask_.parent, JoinType.LEFT).get(ProjectTask_.id)),
                    buildSpecification(criteria.getAssigneeId(), root ->
                        root.join(ProjectTask_.assignee, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getChildrenId(), root ->
                        root.join(ProjectTask_.childrens, JoinType.LEFT).get(ProjectTask_.id)
                    )
                )
            );
        }
        return specification;
    }
}
