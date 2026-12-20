package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.WorkShift;
import com.ocmms.cmms.repository.WorkShiftRepository;
import com.ocmms.cmms.service.criteria.WorkShiftCriteria;
import com.ocmms.cmms.service.dto.WorkShiftDTO;
import com.ocmms.cmms.service.mapper.WorkShiftMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link WorkShift} entities in the database.
 * The main input is a {@link WorkShiftCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link WorkShiftDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class WorkShiftQueryService extends QueryService<WorkShift> {

    private static final Logger LOG = LoggerFactory.getLogger(WorkShiftQueryService.class);

    private final WorkShiftRepository workShiftRepository;

    private final WorkShiftMapper workShiftMapper;

    public WorkShiftQueryService(WorkShiftRepository workShiftRepository, WorkShiftMapper workShiftMapper) {
        this.workShiftRepository = workShiftRepository;
        this.workShiftMapper = workShiftMapper;
    }

    /**
     * Return a {@link Page} of {@link WorkShiftDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<WorkShiftDTO> findByCriteria(WorkShiftCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<WorkShift> specification = createSpecification(criteria);
        return workShiftRepository.findAll(specification, page).map(workShiftMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(WorkShiftCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<WorkShift> specification = createSpecification(criteria);
        return workShiftRepository.count(specification);
    }

    /**
     * Function to convert {@link WorkShiftCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<WorkShift> createSpecification(WorkShiftCriteria criteria) {
        Specification<WorkShift> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), WorkShift_.id),
                    buildStringSpecification(criteria.getShiftCode(), WorkShift_.shiftCode),
                    buildStringSpecification(criteria.getName(), WorkShift_.name),
                    buildSpecification(criteria.getShiftType(), WorkShift_.shiftType),
                    buildRangeSpecification(criteria.getStartTime(), WorkShift_.startTime),
                    buildRangeSpecification(criteria.getEndTime(), WorkShift_.endTime),
                    buildRangeSpecification(criteria.getBreakMinutes(), WorkShift_.breakMinutes),
                    buildSpecification(criteria.getCrossesMidnight(), WorkShift_.crossesMidnight),
                    buildSpecification(criteria.getActive(), WorkShift_.active),
                    buildStringSpecification(criteria.getCreatedBy(), WorkShift_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), WorkShift_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), WorkShift_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), WorkShift_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
