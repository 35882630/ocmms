package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.repository.ProjectRepository;
import com.ocmms.cmms.service.criteria.ProjectCriteria;
import com.ocmms.cmms.service.dto.ProjectDTO;
import com.ocmms.cmms.service.mapper.ProjectMapper;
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
 * Service for executing complex queries for {@link Project} entities in the database.
 * The main input is a {@link ProjectCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProjectDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProjectQueryService extends QueryService<Project> {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectQueryService.class);

    private final ProjectRepository projectRepository;

    private final ProjectMapper projectMapper;

    public ProjectQueryService(ProjectRepository projectRepository, ProjectMapper projectMapper) {
        this.projectRepository = projectRepository;
        this.projectMapper = projectMapper;
    }

    /**
     * Return a {@link Page} of {@link ProjectDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProjectDTO> findByCriteria(ProjectCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Project> specification = createSpecification(criteria);
        return projectRepository.findAll(specification, page).map(projectMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProjectCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Project> specification = createSpecification(criteria);
        return projectRepository.count(specification);
    }

    /**
     * Function to convert {@link ProjectCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Project> createSpecification(ProjectCriteria criteria) {
        Specification<Project> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(Project_.manager, JoinType.LEFT);
                root.fetch(Project_.sponsor, JoinType.LEFT);
                root.fetch(Project_.customer, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), Project_.id),
                    buildStringSpecification(criteria.getProjectCode(), Project_.projectCode),
                    buildStringSpecification(criteria.getName(), Project_.name),
                    buildSpecification(criteria.getProjectType(), Project_.projectType),
                    buildSpecification(criteria.getStatus(), Project_.status),
                    buildSpecification(criteria.getPriority(), Project_.priority),
                    buildRangeSpecification(criteria.getPlannedStart(), Project_.plannedStart),
                    buildRangeSpecification(criteria.getPlannedFinish(), Project_.plannedFinish),
                    buildRangeSpecification(criteria.getActualStart(), Project_.actualStart),
                    buildRangeSpecification(criteria.getActualFinish(), Project_.actualFinish),
                    buildRangeSpecification(criteria.getApprovedBudget(), Project_.approvedBudget),
                    buildRangeSpecification(criteria.getForecastCost(), Project_.forecastCost),
                    buildRangeSpecification(criteria.getActualCost(), Project_.actualCost),
                    buildStringSpecification(criteria.getCreatedBy(), Project_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), Project_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), Project_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), Project_.lastModifiedDate),
                    buildSpecification(criteria.getManagerId(), root ->
                        root.join(Project_.manager, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getSponsorId(), root ->
                        root.join(Project_.sponsor, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getCustomerId(), root -> root.join(Project_.customer, JoinType.LEFT).get(Organization_.id))
                )
            );
        }
        return specification;
    }
}
