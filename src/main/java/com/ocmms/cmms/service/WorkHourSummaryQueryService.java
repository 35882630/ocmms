package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.WorkHourSummary;
import com.ocmms.cmms.repository.WorkHourSummaryRepository;
import com.ocmms.cmms.service.criteria.WorkHourSummaryCriteria;
import com.ocmms.cmms.service.dto.WorkHourSummaryDTO;
import com.ocmms.cmms.service.mapper.WorkHourSummaryMapper;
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
 * Service for executing complex queries for {@link WorkHourSummary} entities in the database.
 * The main input is a {@link WorkHourSummaryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link WorkHourSummaryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class WorkHourSummaryQueryService extends QueryService<WorkHourSummary> {

    private static final Logger LOG = LoggerFactory.getLogger(WorkHourSummaryQueryService.class);

    private final WorkHourSummaryRepository workHourSummaryRepository;

    private final WorkHourSummaryMapper workHourSummaryMapper;

    public WorkHourSummaryQueryService(WorkHourSummaryRepository workHourSummaryRepository, WorkHourSummaryMapper workHourSummaryMapper) {
        this.workHourSummaryRepository = workHourSummaryRepository;
        this.workHourSummaryMapper = workHourSummaryMapper;
    }

    /**
     * Return a {@link Page} of {@link WorkHourSummaryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<WorkHourSummaryDTO> findByCriteria(WorkHourSummaryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<WorkHourSummary> specification = createSpecification(criteria);
        return workHourSummaryRepository.findAll(specification, page).map(workHourSummaryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(WorkHourSummaryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<WorkHourSummary> specification = createSpecification(criteria);
        return workHourSummaryRepository.count(specification);
    }

    /**
     * Function to convert {@link WorkHourSummaryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<WorkHourSummary> createSpecification(WorkHourSummaryCriteria criteria) {
        Specification<WorkHourSummary> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(WorkHourSummary_.member, JoinType.LEFT);
                root.fetch(WorkHourSummary_.plantSection, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), WorkHourSummary_.id),
                    buildSpecification(criteria.getPeriodType(), WorkHourSummary_.periodType),
                    buildRangeSpecification(criteria.getPeriodStart(), WorkHourSummary_.periodStart),
                    buildRangeSpecification(criteria.getPeriodEnd(), WorkHourSummary_.periodEnd),
                    buildRangeSpecification(criteria.getScheduledHours(), WorkHourSummary_.scheduledHours),
                    buildRangeSpecification(criteria.getActualHours(), WorkHourSummary_.actualHours),
                    buildRangeSpecification(criteria.getRegularHours(), WorkHourSummary_.regularHours),
                    buildRangeSpecification(criteria.getOvertimeHours(), WorkHourSummary_.overtimeHours),
                    buildRangeSpecification(criteria.getApprovedOvertimeHours(), WorkHourSummary_.approvedOvertimeHours),
                    buildRangeSpecification(criteria.getLeaveHours(), WorkHourSummary_.leaveHours),
                    buildRangeSpecification(criteria.getAbsenceHours(), WorkHourSummary_.absenceHours),
                    buildRangeSpecification(criteria.getLateCount(), WorkHourSummary_.lateCount),
                    buildRangeSpecification(criteria.getCalculatedAt(), WorkHourSummary_.calculatedAt),
                    buildStringSpecification(criteria.getCreatedBy(), WorkHourSummary_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), WorkHourSummary_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), WorkHourSummary_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), WorkHourSummary_.lastModifiedDate),
                    buildSpecification(criteria.getMemberId(), root ->
                        root.join(WorkHourSummary_.member, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getPlantSectionId(), root ->
                        root.join(WorkHourSummary_.plantSection, JoinType.LEFT).get(PlantSection_.id)
                    )
                )
            );
        }
        return specification;
    }
}
