package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ShiftAssignment;
import com.ocmms.cmms.repository.ShiftAssignmentRepository;
import com.ocmms.cmms.service.criteria.ShiftAssignmentCriteria;
import com.ocmms.cmms.service.dto.ShiftAssignmentDTO;
import com.ocmms.cmms.service.mapper.ShiftAssignmentMapper;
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
 * Service for executing complex queries for {@link ShiftAssignment} entities in the database.
 * The main input is a {@link ShiftAssignmentCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ShiftAssignmentDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ShiftAssignmentQueryService extends QueryService<ShiftAssignment> {

    private static final Logger LOG = LoggerFactory.getLogger(ShiftAssignmentQueryService.class);

    private final ShiftAssignmentRepository shiftAssignmentRepository;

    private final ShiftAssignmentMapper shiftAssignmentMapper;

    public ShiftAssignmentQueryService(ShiftAssignmentRepository shiftAssignmentRepository, ShiftAssignmentMapper shiftAssignmentMapper) {
        this.shiftAssignmentRepository = shiftAssignmentRepository;
        this.shiftAssignmentMapper = shiftAssignmentMapper;
    }

    /**
     * Return a {@link Page} of {@link ShiftAssignmentDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ShiftAssignmentDTO> findByCriteria(ShiftAssignmentCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ShiftAssignment> specification = createSpecification(criteria);
        return shiftAssignmentRepository.findAll(specification, page).map(shiftAssignmentMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ShiftAssignmentCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ShiftAssignment> specification = createSpecification(criteria);
        return shiftAssignmentRepository.count(specification);
    }

    /**
     * Function to convert {@link ShiftAssignmentCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ShiftAssignment> createSpecification(ShiftAssignmentCriteria criteria) {
        Specification<ShiftAssignment> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ShiftAssignment_.schedule, JoinType.LEFT);
                root.fetch(ShiftAssignment_.member, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ShiftAssignment_.id),
                    buildStringSpecification(criteria.getAssignmentCode(), ShiftAssignment_.assignmentCode),
                    buildStringSpecification(criteria.getAssignmentRole(), ShiftAssignment_.assignmentRole),
                    buildSpecification(criteria.getStatus(), ShiftAssignment_.status),
                    buildRangeSpecification(criteria.getAssignedAt(), ShiftAssignment_.assignedAt),
                    buildStringSpecification(criteria.getMemo(), ShiftAssignment_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), ShiftAssignment_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ShiftAssignment_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ShiftAssignment_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ShiftAssignment_.lastModifiedDate),
                    buildSpecification(criteria.getScheduleId(), root ->
                        root.join(ShiftAssignment_.schedule, JoinType.LEFT).get(ProductionShiftSchedule_.id)
                    ),
                    buildSpecification(criteria.getMemberId(), root ->
                        root.join(ShiftAssignment_.member, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
