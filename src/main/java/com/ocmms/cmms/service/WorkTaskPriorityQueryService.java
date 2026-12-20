package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.WorkTaskPriority;
import com.ocmms.cmms.repository.WorkTaskPriorityRepository;
import com.ocmms.cmms.service.criteria.WorkTaskPriorityCriteria;
import com.ocmms.cmms.service.dto.WorkTaskPriorityDTO;
import com.ocmms.cmms.service.mapper.WorkTaskPriorityMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link WorkTaskPriority} entities in the database.
 * The main input is a {@link WorkTaskPriorityCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link WorkTaskPriorityDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class WorkTaskPriorityQueryService extends QueryService<WorkTaskPriority> {

    private static final Logger LOG = LoggerFactory.getLogger(WorkTaskPriorityQueryService.class);

    private final WorkTaskPriorityRepository workTaskPriorityRepository;

    private final WorkTaskPriorityMapper workTaskPriorityMapper;

    public WorkTaskPriorityQueryService(
        WorkTaskPriorityRepository workTaskPriorityRepository,
        WorkTaskPriorityMapper workTaskPriorityMapper
    ) {
        this.workTaskPriorityRepository = workTaskPriorityRepository;
        this.workTaskPriorityMapper = workTaskPriorityMapper;
    }

    /**
     * Return a {@link Page} of {@link WorkTaskPriorityDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<WorkTaskPriorityDTO> findByCriteria(WorkTaskPriorityCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<WorkTaskPriority> specification = createSpecification(criteria);
        return workTaskPriorityRepository.findAll(specification, page).map(workTaskPriorityMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(WorkTaskPriorityCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<WorkTaskPriority> specification = createSpecification(criteria);
        return workTaskPriorityRepository.count(specification);
    }

    /**
     * Function to convert {@link WorkTaskPriorityCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<WorkTaskPriority> createSpecification(WorkTaskPriorityCriteria criteria) {
        Specification<WorkTaskPriority> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), WorkTaskPriority_.id),
                    buildStringSpecification(criteria.getPriority(), WorkTaskPriority_.priority),
                    buildStringSpecification(criteria.getSchedule(), WorkTaskPriority_.schedule),
                    buildStringSpecification(criteria.getComplete(), WorkTaskPriority_.complete),
                    buildStringSpecification(criteria.getDescription(), WorkTaskPriority_.description),
                    buildStringSpecification(criteria.getCreatedBy(), WorkTaskPriority_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), WorkTaskPriority_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), WorkTaskPriority_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), WorkTaskPriority_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
