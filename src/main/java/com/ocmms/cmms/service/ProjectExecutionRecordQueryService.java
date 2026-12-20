package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProjectExecutionRecord;
import com.ocmms.cmms.repository.ProjectExecutionRecordRepository;
import com.ocmms.cmms.service.criteria.ProjectExecutionRecordCriteria;
import com.ocmms.cmms.service.dto.ProjectExecutionRecordDTO;
import com.ocmms.cmms.service.mapper.ProjectExecutionRecordMapper;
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
 * Service for executing complex queries for {@link ProjectExecutionRecord} entities in the database.
 * The main input is a {@link ProjectExecutionRecordCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProjectExecutionRecordDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProjectExecutionRecordQueryService extends QueryService<ProjectExecutionRecord> {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectExecutionRecordQueryService.class);

    private final ProjectExecutionRecordRepository projectExecutionRecordRepository;

    private final ProjectExecutionRecordMapper projectExecutionRecordMapper;

    public ProjectExecutionRecordQueryService(
        ProjectExecutionRecordRepository projectExecutionRecordRepository,
        ProjectExecutionRecordMapper projectExecutionRecordMapper
    ) {
        this.projectExecutionRecordRepository = projectExecutionRecordRepository;
        this.projectExecutionRecordMapper = projectExecutionRecordMapper;
    }

    /**
     * Return a {@link Page} of {@link ProjectExecutionRecordDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProjectExecutionRecordDTO> findByCriteria(ProjectExecutionRecordCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProjectExecutionRecord> specification = createSpecification(criteria);
        return projectExecutionRecordRepository.findAll(specification, page).map(projectExecutionRecordMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProjectExecutionRecordCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProjectExecutionRecord> specification = createSpecification(criteria);
        return projectExecutionRecordRepository.count(specification);
    }

    /**
     * Function to convert {@link ProjectExecutionRecordCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProjectExecutionRecord> createSpecification(ProjectExecutionRecordCriteria criteria) {
        Specification<ProjectExecutionRecord> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProjectExecutionRecord_.projectTask, JoinType.LEFT);
                root.fetch(ProjectExecutionRecord_.recordedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProjectExecutionRecord_.id),
                    buildRangeSpecification(criteria.getExecutionDate(), ProjectExecutionRecord_.executionDate),
                    buildRangeSpecification(criteria.getProgressPct(), ProjectExecutionRecord_.progressPct),
                    buildRangeSpecification(criteria.getWorkedHours(), ProjectExecutionRecord_.workedHours),
                    buildSpecification(criteria.getStatus(), ProjectExecutionRecord_.status),
                    buildRangeSpecification(criteria.getRecordedAt(), ProjectExecutionRecord_.recordedAt),
                    buildStringSpecification(criteria.getCreatedBy(), ProjectExecutionRecord_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProjectExecutionRecord_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProjectExecutionRecord_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProjectExecutionRecord_.lastModifiedDate),
                    buildSpecification(criteria.getProjectTaskId(), root ->
                        root.join(ProjectExecutionRecord_.projectTask, JoinType.LEFT).get(ProjectTask_.id)
                    ),
                    buildSpecification(criteria.getRecordedById(), root ->
                        root.join(ProjectExecutionRecord_.recordedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
