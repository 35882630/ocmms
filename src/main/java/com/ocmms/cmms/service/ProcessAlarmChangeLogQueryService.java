package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProcessAlarmChangeLog;
import com.ocmms.cmms.repository.ProcessAlarmChangeLogRepository;
import com.ocmms.cmms.service.criteria.ProcessAlarmChangeLogCriteria;
import com.ocmms.cmms.service.dto.ProcessAlarmChangeLogDTO;
import com.ocmms.cmms.service.mapper.ProcessAlarmChangeLogMapper;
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
 * Service for executing complex queries for {@link ProcessAlarmChangeLog} entities in the database.
 * The main input is a {@link ProcessAlarmChangeLogCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProcessAlarmChangeLogDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProcessAlarmChangeLogQueryService extends QueryService<ProcessAlarmChangeLog> {

    private static final Logger LOG = LoggerFactory.getLogger(ProcessAlarmChangeLogQueryService.class);

    private final ProcessAlarmChangeLogRepository processAlarmChangeLogRepository;

    private final ProcessAlarmChangeLogMapper processAlarmChangeLogMapper;

    public ProcessAlarmChangeLogQueryService(
        ProcessAlarmChangeLogRepository processAlarmChangeLogRepository,
        ProcessAlarmChangeLogMapper processAlarmChangeLogMapper
    ) {
        this.processAlarmChangeLogRepository = processAlarmChangeLogRepository;
        this.processAlarmChangeLogMapper = processAlarmChangeLogMapper;
    }

    /**
     * Return a {@link Page} of {@link ProcessAlarmChangeLogDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProcessAlarmChangeLogDTO> findByCriteria(ProcessAlarmChangeLogCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProcessAlarmChangeLog> specification = createSpecification(criteria);
        return processAlarmChangeLogRepository.findAll(specification, page).map(processAlarmChangeLogMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProcessAlarmChangeLogCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProcessAlarmChangeLog> specification = createSpecification(criteria);
        return processAlarmChangeLogRepository.count(specification);
    }

    /**
     * Function to convert {@link ProcessAlarmChangeLogCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProcessAlarmChangeLog> createSpecification(ProcessAlarmChangeLogCriteria criteria) {
        Specification<ProcessAlarmChangeLog> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProcessAlarmChangeLog_.releasedBy, JoinType.LEFT);
                root.fetch(ProcessAlarmChangeLog_.reviewedBy, JoinType.LEFT);
                root.fetch(ProcessAlarmChangeLog_.developedBy, JoinType.LEFT);
                root.fetch(ProcessAlarmChangeLog_.processAlarmDefinition, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProcessAlarmChangeLog_.id),
                    buildStringSpecification(criteria.getChangedAttribute(), ProcessAlarmChangeLog_.changedAttribute),
                    buildStringSpecification(criteria.getBeforeValue(), ProcessAlarmChangeLog_.beforeValue),
                    buildStringSpecification(criteria.getNewValue(), ProcessAlarmChangeLog_.newValue),
                    buildStringSpecification(criteria.getChangeReason(), ProcessAlarmChangeLog_.changeReason),
                    buildRangeSpecification(criteria.getChangeDate(), ProcessAlarmChangeLog_.changeDate),
                    buildStringSpecification(criteria.getMemo(), ProcessAlarmChangeLog_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), ProcessAlarmChangeLog_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProcessAlarmChangeLog_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProcessAlarmChangeLog_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProcessAlarmChangeLog_.lastModifiedDate),
                    buildSpecification(criteria.getReleasedById(), root ->
                        root.join(ProcessAlarmChangeLog_.releasedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getReviewedById(), root ->
                        root.join(ProcessAlarmChangeLog_.reviewedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getDevelopedById(), root ->
                        root.join(ProcessAlarmChangeLog_.developedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getProcessAlarmDefinitionId(), root ->
                        root.join(ProcessAlarmChangeLog_.processAlarmDefinition, JoinType.LEFT).get(ProcessAlarmDefinition_.id)
                    )
                )
            );
        }
        return specification;
    }
}
