package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProjectResourceAllocation;
import com.ocmms.cmms.repository.ProjectResourceAllocationRepository;
import com.ocmms.cmms.service.criteria.ProjectResourceAllocationCriteria;
import com.ocmms.cmms.service.dto.ProjectResourceAllocationDTO;
import com.ocmms.cmms.service.mapper.ProjectResourceAllocationMapper;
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
 * Service for executing complex queries for {@link ProjectResourceAllocation} entities in the database.
 * The main input is a {@link ProjectResourceAllocationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProjectResourceAllocationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProjectResourceAllocationQueryService extends QueryService<ProjectResourceAllocation> {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectResourceAllocationQueryService.class);

    private final ProjectResourceAllocationRepository projectResourceAllocationRepository;

    private final ProjectResourceAllocationMapper projectResourceAllocationMapper;

    public ProjectResourceAllocationQueryService(
        ProjectResourceAllocationRepository projectResourceAllocationRepository,
        ProjectResourceAllocationMapper projectResourceAllocationMapper
    ) {
        this.projectResourceAllocationRepository = projectResourceAllocationRepository;
        this.projectResourceAllocationMapper = projectResourceAllocationMapper;
    }

    /**
     * Return a {@link Page} of {@link ProjectResourceAllocationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProjectResourceAllocationDTO> findByCriteria(ProjectResourceAllocationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProjectResourceAllocation> specification = createSpecification(criteria);
        return projectResourceAllocationRepository.findAll(specification, page).map(projectResourceAllocationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProjectResourceAllocationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProjectResourceAllocation> specification = createSpecification(criteria);
        return projectResourceAllocationRepository.count(specification);
    }

    /**
     * Function to convert {@link ProjectResourceAllocationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProjectResourceAllocation> createSpecification(ProjectResourceAllocationCriteria criteria) {
        Specification<ProjectResourceAllocation> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProjectResourceAllocation_.project, JoinType.LEFT);
                root.fetch(ProjectResourceAllocation_.projectTask, JoinType.LEFT);
                root.fetch(ProjectResourceAllocation_.member, JoinType.LEFT);
                root.fetch(ProjectResourceAllocation_.equipment, JoinType.LEFT);
                root.fetch(ProjectResourceAllocation_.materialInventory, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProjectResourceAllocation_.id),
                    buildStringSpecification(criteria.getAllocationCode(), ProjectResourceAllocation_.allocationCode),
                    buildSpecification(criteria.getResourceType(), ProjectResourceAllocation_.resourceType),
                    buildStringSpecification(criteria.getResourceName(), ProjectResourceAllocation_.resourceName),
                    buildRangeSpecification(criteria.getPlannedQuantity(), ProjectResourceAllocation_.plannedQuantity),
                    buildRangeSpecification(criteria.getActualQuantity(), ProjectResourceAllocation_.actualQuantity),
                    buildStringSpecification(criteria.getUnit(), ProjectResourceAllocation_.unit),
                    buildRangeSpecification(criteria.getPlannedHours(), ProjectResourceAllocation_.plannedHours),
                    buildRangeSpecification(criteria.getActualHours(), ProjectResourceAllocation_.actualHours),
                    buildRangeSpecification(criteria.getPlannedCost(), ProjectResourceAllocation_.plannedCost),
                    buildRangeSpecification(criteria.getActualCost(), ProjectResourceAllocation_.actualCost),
                    buildRangeSpecification(criteria.getAssignedFrom(), ProjectResourceAllocation_.assignedFrom),
                    buildRangeSpecification(criteria.getAssignedTo(), ProjectResourceAllocation_.assignedTo),
                    buildSpecification(criteria.getStatus(), ProjectResourceAllocation_.status),
                    buildStringSpecification(criteria.getCreatedBy(), ProjectResourceAllocation_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProjectResourceAllocation_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProjectResourceAllocation_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProjectResourceAllocation_.lastModifiedDate),
                    buildSpecification(criteria.getProjectId(), root ->
                        root.join(ProjectResourceAllocation_.project, JoinType.LEFT).get(Project_.id)
                    ),
                    buildSpecification(criteria.getProjectTaskId(), root ->
                        root.join(ProjectResourceAllocation_.projectTask, JoinType.LEFT).get(ProjectTask_.id)
                    ),
                    buildSpecification(criteria.getMemberId(), root ->
                        root.join(ProjectResourceAllocation_.member, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getEquipmentId(), root ->
                        root.join(ProjectResourceAllocation_.equipment, JoinType.LEFT).get(Equipment_.id)
                    ),
                    buildSpecification(criteria.getMaterialInventoryId(), root ->
                        root.join(ProjectResourceAllocation_.materialInventory, JoinType.LEFT).get(MaterialInventory_.id)
                    )
                )
            );
        }
        return specification;
    }
}
