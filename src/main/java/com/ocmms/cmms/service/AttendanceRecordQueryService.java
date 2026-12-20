package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.AttendanceRecord;
import com.ocmms.cmms.repository.AttendanceRecordRepository;
import com.ocmms.cmms.service.criteria.AttendanceRecordCriteria;
import com.ocmms.cmms.service.dto.AttendanceRecordDTO;
import com.ocmms.cmms.service.mapper.AttendanceRecordMapper;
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
 * Service for executing complex queries for {@link AttendanceRecord} entities in the database.
 * The main input is a {@link AttendanceRecordCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AttendanceRecordDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AttendanceRecordQueryService extends QueryService<AttendanceRecord> {

    private static final Logger LOG = LoggerFactory.getLogger(AttendanceRecordQueryService.class);

    private final AttendanceRecordRepository attendanceRecordRepository;

    private final AttendanceRecordMapper attendanceRecordMapper;

    public AttendanceRecordQueryService(
        AttendanceRecordRepository attendanceRecordRepository,
        AttendanceRecordMapper attendanceRecordMapper
    ) {
        this.attendanceRecordRepository = attendanceRecordRepository;
        this.attendanceRecordMapper = attendanceRecordMapper;
    }

    /**
     * Return a {@link Page} of {@link AttendanceRecordDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AttendanceRecordDTO> findByCriteria(AttendanceRecordCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AttendanceRecord> specification = createSpecification(criteria);
        return attendanceRecordRepository.findAll(specification, page).map(attendanceRecordMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AttendanceRecordCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<AttendanceRecord> specification = createSpecification(criteria);
        return attendanceRecordRepository.count(specification);
    }

    /**
     * Function to convert {@link AttendanceRecordCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AttendanceRecord> createSpecification(AttendanceRecordCriteria criteria) {
        Specification<AttendanceRecord> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(AttendanceRecord_.member, JoinType.LEFT);
                root.fetch(AttendanceRecord_.shiftAssignment, JoinType.LEFT);
                root.fetch(AttendanceRecord_.leaveRequest, JoinType.LEFT);
                root.fetch(AttendanceRecord_.checkInRead, JoinType.LEFT);
                root.fetch(AttendanceRecord_.checkOutRead, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), AttendanceRecord_.id),
                    buildStringSpecification(criteria.getRecordCode(), AttendanceRecord_.recordCode),
                    buildRangeSpecification(criteria.getWorkDate(), AttendanceRecord_.workDate),
                    buildRangeSpecification(criteria.getCheckInAt(), AttendanceRecord_.checkInAt),
                    buildRangeSpecification(criteria.getCheckOutAt(), AttendanceRecord_.checkOutAt),
                    buildRangeSpecification(criteria.getBreakMinutes(), AttendanceRecord_.breakMinutes),
                    buildRangeSpecification(criteria.getWorkedMinutes(), AttendanceRecord_.workedMinutes),
                    buildRangeSpecification(criteria.getOvertimeMinutes(), AttendanceRecord_.overtimeMinutes),
                    buildRangeSpecification(criteria.getLateMinutes(), AttendanceRecord_.lateMinutes),
                    buildRangeSpecification(criteria.getEarlyLeaveMinutes(), AttendanceRecord_.earlyLeaveMinutes),
                    buildSpecification(criteria.getStatus(), AttendanceRecord_.status),
                    buildSpecification(criteria.getSource(), AttendanceRecord_.source),
                    buildStringSpecification(criteria.getCorrectionReason(), AttendanceRecord_.correctionReason),
                    buildStringSpecification(criteria.getCreatedBy(), AttendanceRecord_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), AttendanceRecord_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), AttendanceRecord_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), AttendanceRecord_.lastModifiedDate),
                    buildSpecification(criteria.getMemberId(), root ->
                        root.join(AttendanceRecord_.member, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getShiftAssignmentId(), root ->
                        root.join(AttendanceRecord_.shiftAssignment, JoinType.LEFT).get(ShiftAssignment_.id)
                    ),
                    buildSpecification(criteria.getLeaveRequestId(), root ->
                        root.join(AttendanceRecord_.leaveRequest, JoinType.LEFT).get(LeaveRequest_.id)
                    ),
                    buildSpecification(criteria.getCheckInReadId(), root ->
                        root.join(AttendanceRecord_.checkInRead, JoinType.LEFT).get(RfidReadRecord_.id)
                    ),
                    buildSpecification(criteria.getCheckOutReadId(), root ->
                        root.join(AttendanceRecord_.checkOutRead, JoinType.LEFT).get(RfidReadRecord_.id)
                    )
                )
            );
        }
        return specification;
    }
}
