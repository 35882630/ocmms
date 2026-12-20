package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.AlarmPriority;
import com.ocmms.cmms.repository.AlarmPriorityRepository;
import com.ocmms.cmms.service.criteria.AlarmPriorityCriteria;
import com.ocmms.cmms.service.dto.AlarmPriorityDTO;
import com.ocmms.cmms.service.mapper.AlarmPriorityMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link AlarmPriority} entities in the database.
 * The main input is a {@link AlarmPriorityCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AlarmPriorityDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AlarmPriorityQueryService extends QueryService<AlarmPriority> {

    private static final Logger LOG = LoggerFactory.getLogger(AlarmPriorityQueryService.class);

    private final AlarmPriorityRepository alarmPriorityRepository;

    private final AlarmPriorityMapper alarmPriorityMapper;

    public AlarmPriorityQueryService(AlarmPriorityRepository alarmPriorityRepository, AlarmPriorityMapper alarmPriorityMapper) {
        this.alarmPriorityRepository = alarmPriorityRepository;
        this.alarmPriorityMapper = alarmPriorityMapper;
    }

    /**
     * Return a {@link Page} of {@link AlarmPriorityDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AlarmPriorityDTO> findByCriteria(AlarmPriorityCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AlarmPriority> specification = createSpecification(criteria);
        return alarmPriorityRepository.findAll(specification, page).map(alarmPriorityMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AlarmPriorityCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<AlarmPriority> specification = createSpecification(criteria);
        return alarmPriorityRepository.count(specification);
    }

    /**
     * Function to convert {@link AlarmPriorityCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AlarmPriority> createSpecification(AlarmPriorityCriteria criteria) {
        Specification<AlarmPriority> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), AlarmPriority_.id),
                    buildStringSpecification(criteria.getCode(), AlarmPriority_.code),
                    buildStringSpecification(criteria.getDescription(), AlarmPriority_.description),
                    buildStringSpecification(criteria.getCreatedBy(), AlarmPriority_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), AlarmPriority_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), AlarmPriority_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), AlarmPriority_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
