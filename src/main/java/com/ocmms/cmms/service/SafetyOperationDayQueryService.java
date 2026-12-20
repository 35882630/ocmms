package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.SafetyOperationDay;
import com.ocmms.cmms.repository.SafetyOperationDayRepository;
import com.ocmms.cmms.service.criteria.SafetyOperationDayCriteria;
import com.ocmms.cmms.service.dto.SafetyOperationDayDTO;
import com.ocmms.cmms.service.mapper.SafetyOperationDayMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link SafetyOperationDay} entities in the database.
 * The main input is a {@link SafetyOperationDayCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link SafetyOperationDayDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SafetyOperationDayQueryService extends QueryService<SafetyOperationDay> {

    private static final Logger LOG = LoggerFactory.getLogger(SafetyOperationDayQueryService.class);

    private final SafetyOperationDayRepository safetyOperationDayRepository;

    private final SafetyOperationDayMapper safetyOperationDayMapper;

    public SafetyOperationDayQueryService(
        SafetyOperationDayRepository safetyOperationDayRepository,
        SafetyOperationDayMapper safetyOperationDayMapper
    ) {
        this.safetyOperationDayRepository = safetyOperationDayRepository;
        this.safetyOperationDayMapper = safetyOperationDayMapper;
    }

    /**
     * Return a {@link Page} of {@link SafetyOperationDayDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SafetyOperationDayDTO> findByCriteria(SafetyOperationDayCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<SafetyOperationDay> specification = createSpecification(criteria);
        return safetyOperationDayRepository.findAll(specification, page).map(safetyOperationDayMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SafetyOperationDayCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<SafetyOperationDay> specification = createSpecification(criteria);
        return safetyOperationDayRepository.count(specification);
    }

    /**
     * Function to convert {@link SafetyOperationDayCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<SafetyOperationDay> createSpecification(SafetyOperationDayCriteria criteria) {
        Specification<SafetyOperationDay> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), SafetyOperationDay_.id),
                    buildSpecification(criteria.getSafetyDayType(), SafetyOperationDay_.safetyDayType),
                    buildRangeSpecification(criteria.getStartDay(), SafetyOperationDay_.startDay),
                    buildRangeSpecification(criteria.getDays(), SafetyOperationDay_.days),
                    buildRangeSpecification(criteria.getEndDay(), SafetyOperationDay_.endDay),
                    buildStringSpecification(criteria.getMemo(), SafetyOperationDay_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), SafetyOperationDay_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), SafetyOperationDay_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), SafetyOperationDay_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), SafetyOperationDay_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
