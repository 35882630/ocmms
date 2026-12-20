package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.OvertimeRegister;
import com.ocmms.cmms.repository.OvertimeRegisterRepository;
import com.ocmms.cmms.service.criteria.OvertimeRegisterCriteria;
import com.ocmms.cmms.service.dto.OvertimeRegisterDTO;
import com.ocmms.cmms.service.mapper.OvertimeRegisterMapper;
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
 * Service for executing complex queries for {@link OvertimeRegister} entities in the database.
 * The main input is a {@link OvertimeRegisterCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link OvertimeRegisterDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class OvertimeRegisterQueryService extends QueryService<OvertimeRegister> {

    private static final Logger LOG = LoggerFactory.getLogger(OvertimeRegisterQueryService.class);

    private final OvertimeRegisterRepository overtimeRegisterRepository;

    private final OvertimeRegisterMapper overtimeRegisterMapper;

    public OvertimeRegisterQueryService(
        OvertimeRegisterRepository overtimeRegisterRepository,
        OvertimeRegisterMapper overtimeRegisterMapper
    ) {
        this.overtimeRegisterRepository = overtimeRegisterRepository;
        this.overtimeRegisterMapper = overtimeRegisterMapper;
    }

    /**
     * Return a {@link Page} of {@link OvertimeRegisterDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<OvertimeRegisterDTO> findByCriteria(OvertimeRegisterCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<OvertimeRegister> specification = createSpecification(criteria);
        return overtimeRegisterRepository.findAll(specification, page).map(overtimeRegisterMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(OvertimeRegisterCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<OvertimeRegister> specification = createSpecification(criteria);
        return overtimeRegisterRepository.count(specification);
    }

    /**
     * Function to convert {@link OvertimeRegisterCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<OvertimeRegister> createSpecification(OvertimeRegisterCriteria criteria) {
        Specification<OvertimeRegister> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(OvertimeRegister_.requester, JoinType.LEFT);
                root.fetch(OvertimeRegister_.approvedBy, JoinType.LEFT);
                root.fetch(OvertimeRegister_.confirmedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), OvertimeRegister_.id),
                    buildStringSpecification(criteria.getRequestCode(), OvertimeRegister_.requestCode),
                    buildRangeSpecification(criteria.getStartDateTime(), OvertimeRegister_.startDateTime),
                    buildRangeSpecification(criteria.getEndDateTime(), OvertimeRegister_.endDateTime),
                    buildStringSpecification(criteria.getDescription(), OvertimeRegister_.description),
                    buildRangeSpecification(criteria.getOvertimeHours(), OvertimeRegister_.overtimeHours),
                    buildRangeSpecification(criteria.getApprovedHours(), OvertimeRegister_.approvedHours),
                    buildRangeSpecification(criteria.getConfirmedHours(), OvertimeRegister_.confirmedHours),
                    buildSpecification(criteria.getPayroll(), OvertimeRegister_.payroll),
                    buildSpecification(criteria.getOvertimeType(), OvertimeRegister_.overtimeType),
                    buildSpecification(criteria.getCompensationType(), OvertimeRegister_.compensationType),
                    buildSpecification(criteria.getStatus(), OvertimeRegister_.status),
                    buildRangeSpecification(criteria.getSubmittedAt(), OvertimeRegister_.submittedAt),
                    buildRangeSpecification(criteria.getRequestDate(), OvertimeRegister_.requestDate),
                    buildRangeSpecification(criteria.getRequestApproveDate(), OvertimeRegister_.requestApproveDate),
                    buildRangeSpecification(criteria.getConfirmApproveDate(), OvertimeRegister_.confirmApproveDate),
                    buildStringSpecification(criteria.getMemo(), OvertimeRegister_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), OvertimeRegister_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), OvertimeRegister_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), OvertimeRegister_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), OvertimeRegister_.lastModifiedDate),
                    buildSpecification(criteria.getRequesterId(), root ->
                        root.join(OvertimeRegister_.requester, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getApprovedById(), root ->
                        root.join(OvertimeRegister_.approvedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getConfirmedById(), root ->
                        root.join(OvertimeRegister_.confirmedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
