package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.LeaveRequest;
import com.ocmms.cmms.repository.LeaveRequestRepository;
import com.ocmms.cmms.service.criteria.LeaveRequestCriteria;
import com.ocmms.cmms.service.dto.LeaveRequestDTO;
import com.ocmms.cmms.service.mapper.LeaveRequestMapper;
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
 * Service for executing complex queries for {@link LeaveRequest} entities in the database.
 * The main input is a {@link LeaveRequestCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link LeaveRequestDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class LeaveRequestQueryService extends QueryService<LeaveRequest> {

    private static final Logger LOG = LoggerFactory.getLogger(LeaveRequestQueryService.class);

    private final LeaveRequestRepository leaveRequestRepository;

    private final LeaveRequestMapper leaveRequestMapper;

    public LeaveRequestQueryService(LeaveRequestRepository leaveRequestRepository, LeaveRequestMapper leaveRequestMapper) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.leaveRequestMapper = leaveRequestMapper;
    }

    /**
     * Return a {@link Page} of {@link LeaveRequestDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<LeaveRequestDTO> findByCriteria(LeaveRequestCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<LeaveRequest> specification = createSpecification(criteria);
        return leaveRequestRepository.findAll(specification, page).map(leaveRequestMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(LeaveRequestCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<LeaveRequest> specification = createSpecification(criteria);
        return leaveRequestRepository.count(specification);
    }

    /**
     * Function to convert {@link LeaveRequestCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<LeaveRequest> createSpecification(LeaveRequestCriteria criteria) {
        Specification<LeaveRequest> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(LeaveRequest_.requestor, JoinType.LEFT);
                root.fetch(LeaveRequest_.approver, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), LeaveRequest_.id),
                    buildStringSpecification(criteria.getRequestCode(), LeaveRequest_.requestCode),
                    buildSpecification(criteria.getLeaveType(), LeaveRequest_.leaveType),
                    buildRangeSpecification(criteria.getStartDateTime(), LeaveRequest_.startDateTime),
                    buildRangeSpecification(criteria.getEndDateTime(), LeaveRequest_.endDateTime),
                    buildRangeSpecification(criteria.getApproveDateTime(), LeaveRequest_.approveDateTime),
                    buildRangeSpecification(criteria.getRequestDate(), LeaveRequest_.requestDate),
                    buildRangeSpecification(criteria.getDurationHours(), LeaveRequest_.durationHours),
                    buildStringSpecification(criteria.getDescription(), LeaveRequest_.description),
                    buildStringSpecification(criteria.getAttachments(), LeaveRequest_.attachments),
                    buildSpecification(criteria.getStatus(), LeaveRequest_.status),
                    buildRangeSpecification(criteria.getSubmittedAt(), LeaveRequest_.submittedAt),
                    buildStringSpecification(criteria.getDecisionComment(), LeaveRequest_.decisionComment),
                    buildStringSpecification(criteria.getCreatedBy(), LeaveRequest_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), LeaveRequest_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), LeaveRequest_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), LeaveRequest_.lastModifiedDate),
                    buildSpecification(criteria.getRequestorId(), root ->
                        root.join(LeaveRequest_.requestor, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getApproverId(), root ->
                        root.join(LeaveRequest_.approver, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
