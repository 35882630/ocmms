package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.repository.WorkTaskRepository;
import com.ocmms.cmms.service.criteria.WorkTaskCriteria;
import com.ocmms.cmms.service.dto.WorkTaskDTO;
import com.ocmms.cmms.service.mapper.WorkTaskMapper;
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
 * Service for executing complex queries for {@link WorkTask} entities in the database.
 * The main input is a {@link WorkTaskCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link WorkTaskDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class WorkTaskQueryService extends QueryService<WorkTask> {

    private static final Logger LOG = LoggerFactory.getLogger(WorkTaskQueryService.class);

    private final WorkTaskRepository workTaskRepository;

    private final WorkTaskMapper workTaskMapper;

    public WorkTaskQueryService(WorkTaskRepository workTaskRepository, WorkTaskMapper workTaskMapper) {
        this.workTaskRepository = workTaskRepository;
        this.workTaskMapper = workTaskMapper;
    }

    /**
     * Return a {@link Page} of {@link WorkTaskDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<WorkTaskDTO> findByCriteria(WorkTaskCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<WorkTask> specification = createSpecification(criteria);
        return workTaskRepository.fetchBagRelationships(workTaskRepository.findAll(specification, page)).map(workTaskMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(WorkTaskCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<WorkTask> specification = createSpecification(criteria);
        return workTaskRepository.count(specification);
    }

    /**
     * Function to convert {@link WorkTaskCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<WorkTask> createSpecification(WorkTaskCriteria criteria) {
        Specification<WorkTask> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(WorkTask_.observationHazardous, JoinType.LEFT);
                root.fetch(WorkTask_.workTaskPriority, JoinType.LEFT);
                root.fetch(WorkTask_.owner, JoinType.LEFT);
                root.fetch(WorkTask_.observationStatus, JoinType.LEFT);
                root.fetch(WorkTask_.approver, JoinType.LEFT);
            }
            return null;
        });
        if (
            criteria != null &&
            (criteria.getFunctionalLocationId() != null || criteria.getEquipmentId() != null || criteria.getWorkTaskCategoriesId() != null)
        ) {
            specification = specification.and((root, query, builder) -> {
                query.distinct(true);
                return null;
            });
        }
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), WorkTask_.id),
                    buildStringSpecification(criteria.getTaskNumber(), WorkTask_.taskNumber),
                    buildStringSpecification(criteria.getDescription(), WorkTask_.description),
                    buildStringSpecification(criteria.getMemo(), WorkTask_.memo),
                    buildRangeSpecification(criteria.getPlannedCompletionDate(), WorkTask_.plannedCompletionDate),
                    buildRangeSpecification(criteria.getActualCompletionDate(), WorkTask_.actualCompletionDate),
                    buildStringSpecification(criteria.getCreatedBy(), WorkTask_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), WorkTask_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), WorkTask_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), WorkTask_.lastModifiedDate),
                    buildSpecification(criteria.getObservationHazardousId(), root ->
                        root.join(WorkTask_.observationHazardous, JoinType.LEFT).get(ObservationHazardous_.id)
                    ),
                    buildSpecification(criteria.getWorkTaskPriorityId(), root ->
                        root.join(WorkTask_.workTaskPriority, JoinType.LEFT).get(WorkTaskPriority_.id)
                    ),
                    buildSpecification(criteria.getOwnerId(), root ->
                        root.join(WorkTask_.owner, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getObservationStatusId(), root ->
                        root.join(WorkTask_.observationStatus, JoinType.LEFT).get(ObservationStatus_.id)
                    ),
                    buildSpecification(criteria.getApproverId(), root ->
                        root.join(WorkTask_.approver, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getFunctionalLocationId(), root ->
                        root.join(WorkTask_.functionalLocations, JoinType.LEFT).get(FunctionalLocation_.id)
                    ),
                    buildSpecification(criteria.getEquipmentId(), root ->
                        root.join(WorkTask_.equipments, JoinType.LEFT).get(Equipment_.id)
                    ),
                    buildSpecification(criteria.getWorkTaskCategoriesId(), root ->
                        root.join(WorkTask_.workTaskCategorieses, JoinType.LEFT).get(WorkTaskCategory_.id)
                    )
                )
            );
        }
        return specification;
    }
}
