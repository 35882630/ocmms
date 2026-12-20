package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.WorkPermitRiskAnalysis;
import com.ocmms.cmms.repository.WorkPermitRiskAnalysisRepository;
import com.ocmms.cmms.service.criteria.WorkPermitRiskAnalysisCriteria;
import com.ocmms.cmms.service.dto.WorkPermitRiskAnalysisDTO;
import com.ocmms.cmms.service.mapper.WorkPermitRiskAnalysisMapper;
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
 * Service for executing complex queries for {@link WorkPermitRiskAnalysis} entities in the database.
 * The main input is a {@link WorkPermitRiskAnalysisCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link WorkPermitRiskAnalysisDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class WorkPermitRiskAnalysisQueryService extends QueryService<WorkPermitRiskAnalysis> {

    private static final Logger LOG = LoggerFactory.getLogger(WorkPermitRiskAnalysisQueryService.class);

    private final WorkPermitRiskAnalysisRepository workPermitRiskAnalysisRepository;

    private final WorkPermitRiskAnalysisMapper workPermitRiskAnalysisMapper;

    public WorkPermitRiskAnalysisQueryService(
        WorkPermitRiskAnalysisRepository workPermitRiskAnalysisRepository,
        WorkPermitRiskAnalysisMapper workPermitRiskAnalysisMapper
    ) {
        this.workPermitRiskAnalysisRepository = workPermitRiskAnalysisRepository;
        this.workPermitRiskAnalysisMapper = workPermitRiskAnalysisMapper;
    }

    /**
     * Return a {@link Page} of {@link WorkPermitRiskAnalysisDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<WorkPermitRiskAnalysisDTO> findByCriteria(WorkPermitRiskAnalysisCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<WorkPermitRiskAnalysis> specification = createSpecification(criteria);
        return workPermitRiskAnalysisRepository.findAll(specification, page).map(workPermitRiskAnalysisMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(WorkPermitRiskAnalysisCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<WorkPermitRiskAnalysis> specification = createSpecification(criteria);
        return workPermitRiskAnalysisRepository.count(specification);
    }

    /**
     * Function to convert {@link WorkPermitRiskAnalysisCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<WorkPermitRiskAnalysis> createSpecification(WorkPermitRiskAnalysisCriteria criteria) {
        Specification<WorkPermitRiskAnalysis> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(WorkPermitRiskAnalysis_.workPermit, JoinType.LEFT);
                root.fetch(WorkPermitRiskAnalysis_.assessedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), WorkPermitRiskAnalysis_.id),
                    buildRangeSpecification(criteria.getRiskNumber(), WorkPermitRiskAnalysis_.riskNumber),
                    buildStringSpecification(criteria.getHazard(), WorkPermitRiskAnalysis_.hazard),
                    buildStringSpecification(criteria.getPotentialConsequence(), WorkPermitRiskAnalysis_.potentialConsequence),
                    buildSpecification(criteria.getLikelihood(), WorkPermitRiskAnalysis_.likelihood),
                    buildSpecification(criteria.getSeverity(), WorkPermitRiskAnalysis_.severity),
                    buildSpecification(criteria.getInitialRiskLevel(), WorkPermitRiskAnalysis_.initialRiskLevel),
                    buildStringSpecification(criteria.getControlMeasures(), WorkPermitRiskAnalysis_.controlMeasures),
                    buildSpecification(criteria.getResidualRiskLevel(), WorkPermitRiskAnalysis_.residualRiskLevel),
                    buildStringSpecification(criteria.getResponsiblePerson(), WorkPermitRiskAnalysis_.responsiblePerson),
                    buildSpecification(criteria.getControlVerified(), WorkPermitRiskAnalysis_.controlVerified),
                    buildRangeSpecification(criteria.getReviewedAt(), WorkPermitRiskAnalysis_.reviewedAt),
                    buildStringSpecification(criteria.getCreatedBy(), WorkPermitRiskAnalysis_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), WorkPermitRiskAnalysis_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), WorkPermitRiskAnalysis_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), WorkPermitRiskAnalysis_.lastModifiedDate),
                    buildSpecification(criteria.getWorkPermitId(), root ->
                        root.join(WorkPermitRiskAnalysis_.workPermit, JoinType.LEFT).get(WorkPermit_.id)
                    ),
                    buildSpecification(criteria.getAssessedById(), root ->
                        root.join(WorkPermitRiskAnalysis_.assessedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
