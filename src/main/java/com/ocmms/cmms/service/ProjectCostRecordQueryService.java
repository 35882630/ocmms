package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProjectCostRecord;
import com.ocmms.cmms.repository.ProjectCostRecordRepository;
import com.ocmms.cmms.service.criteria.ProjectCostRecordCriteria;
import com.ocmms.cmms.service.dto.ProjectCostRecordDTO;
import com.ocmms.cmms.service.mapper.ProjectCostRecordMapper;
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
 * Service for executing complex queries for {@link ProjectCostRecord} entities in the database.
 * The main input is a {@link ProjectCostRecordCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProjectCostRecordDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProjectCostRecordQueryService extends QueryService<ProjectCostRecord> {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectCostRecordQueryService.class);

    private final ProjectCostRecordRepository projectCostRecordRepository;

    private final ProjectCostRecordMapper projectCostRecordMapper;

    public ProjectCostRecordQueryService(
        ProjectCostRecordRepository projectCostRecordRepository,
        ProjectCostRecordMapper projectCostRecordMapper
    ) {
        this.projectCostRecordRepository = projectCostRecordRepository;
        this.projectCostRecordMapper = projectCostRecordMapper;
    }

    /**
     * Return a {@link Page} of {@link ProjectCostRecordDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProjectCostRecordDTO> findByCriteria(ProjectCostRecordCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProjectCostRecord> specification = createSpecification(criteria);
        return projectCostRecordRepository.findAll(specification, page).map(projectCostRecordMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProjectCostRecordCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProjectCostRecord> specification = createSpecification(criteria);
        return projectCostRecordRepository.count(specification);
    }

    /**
     * Function to convert {@link ProjectCostRecordCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProjectCostRecord> createSpecification(ProjectCostRecordCriteria criteria) {
        Specification<ProjectCostRecord> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProjectCostRecord_.project, JoinType.LEFT);
                root.fetch(ProjectCostRecord_.projectTask, JoinType.LEFT);
                root.fetch(ProjectCostRecord_.resourceAllocation, JoinType.LEFT);
                root.fetch(ProjectCostRecord_.currency, JoinType.LEFT);
                root.fetch(ProjectCostRecord_.approvedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProjectCostRecord_.id),
                    buildStringSpecification(criteria.getCostCode(), ProjectCostRecord_.costCode),
                    buildSpecification(criteria.getCostType(), ProjectCostRecord_.costType),
                    buildRangeSpecification(criteria.getIncurredAt(), ProjectCostRecord_.incurredAt),
                    buildRangeSpecification(criteria.getAmount(), ProjectCostRecord_.amount),
                    buildRangeSpecification(criteria.getTaxAmount(), ProjectCostRecord_.taxAmount),
                    buildStringSpecification(criteria.getInvoiceNumber(), ProjectCostRecord_.invoiceNumber),
                    buildStringSpecification(criteria.getVendorName(), ProjectCostRecord_.vendorName),
                    buildStringSpecification(criteria.getDescription(), ProjectCostRecord_.description),
                    buildSpecification(criteria.getStatus(), ProjectCostRecord_.status),
                    buildRangeSpecification(criteria.getRecordedAt(), ProjectCostRecord_.recordedAt),
                    buildStringSpecification(criteria.getCreatedBy(), ProjectCostRecord_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProjectCostRecord_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProjectCostRecord_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProjectCostRecord_.lastModifiedDate),
                    buildSpecification(criteria.getProjectId(), root ->
                        root.join(ProjectCostRecord_.project, JoinType.LEFT).get(Project_.id)
                    ),
                    buildSpecification(criteria.getProjectTaskId(), root ->
                        root.join(ProjectCostRecord_.projectTask, JoinType.LEFT).get(ProjectTask_.id)
                    ),
                    buildSpecification(criteria.getResourceAllocationId(), root ->
                        root.join(ProjectCostRecord_.resourceAllocation, JoinType.LEFT).get(ProjectResourceAllocation_.id)
                    ),
                    buildSpecification(criteria.getCurrencyId(), root ->
                        root.join(ProjectCostRecord_.currency, JoinType.LEFT).get(Currency_.id)
                    ),
                    buildSpecification(criteria.getApprovedById(), root ->
                        root.join(ProjectCostRecord_.approvedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
