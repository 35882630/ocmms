package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.SolarFaultDiagnosis;
import com.ocmms.cmms.repository.SolarFaultDiagnosisRepository;
import com.ocmms.cmms.service.criteria.SolarFaultDiagnosisCriteria;
import com.ocmms.cmms.service.dto.SolarFaultDiagnosisDTO;
import com.ocmms.cmms.service.mapper.SolarFaultDiagnosisMapper;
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
 * Service for executing complex queries for {@link SolarFaultDiagnosis} entities in the database.
 * The main input is a {@link SolarFaultDiagnosisCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link SolarFaultDiagnosisDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SolarFaultDiagnosisQueryService extends QueryService<SolarFaultDiagnosis> {

    private static final Logger LOG = LoggerFactory.getLogger(SolarFaultDiagnosisQueryService.class);

    private final SolarFaultDiagnosisRepository solarFaultDiagnosisRepository;

    private final SolarFaultDiagnosisMapper solarFaultDiagnosisMapper;

    public SolarFaultDiagnosisQueryService(
        SolarFaultDiagnosisRepository solarFaultDiagnosisRepository,
        SolarFaultDiagnosisMapper solarFaultDiagnosisMapper
    ) {
        this.solarFaultDiagnosisRepository = solarFaultDiagnosisRepository;
        this.solarFaultDiagnosisMapper = solarFaultDiagnosisMapper;
    }

    /**
     * Return a {@link Page} of {@link SolarFaultDiagnosisDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SolarFaultDiagnosisDTO> findByCriteria(SolarFaultDiagnosisCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<SolarFaultDiagnosis> specification = createSpecification(criteria);
        return solarFaultDiagnosisRepository.findAll(specification, page).map(solarFaultDiagnosisMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SolarFaultDiagnosisCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<SolarFaultDiagnosis> specification = createSpecification(criteria);
        return solarFaultDiagnosisRepository.count(specification);
    }

    /**
     * Function to convert {@link SolarFaultDiagnosisCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<SolarFaultDiagnosis> createSpecification(SolarFaultDiagnosisCriteria criteria) {
        Specification<SolarFaultDiagnosis> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(SolarFaultDiagnosis_.inverter, JoinType.LEFT);
                root.fetch(SolarFaultDiagnosis_.dcArray, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), SolarFaultDiagnosis_.id),
                    buildSpecification(criteria.getDiagnosisType(), SolarFaultDiagnosis_.diagnosisType),
                    buildSpecification(criteria.getSeverity(), SolarFaultDiagnosis_.severity),
                    buildSpecification(criteria.getStatus(), SolarFaultDiagnosis_.status),
                    buildRangeSpecification(criteria.getDetectedAt(), SolarFaultDiagnosis_.detectedAt),
                    buildRangeSpecification(criteria.getLastDetectedAt(), SolarFaultDiagnosis_.lastDetectedAt),
                    buildRangeSpecification(criteria.getResolvedAt(), SolarFaultDiagnosis_.resolvedAt),
                    buildRangeSpecification(criteria.getExpectedPowerKw(), SolarFaultDiagnosis_.expectedPowerKw),
                    buildRangeSpecification(criteria.getMeasuredPowerKw(), SolarFaultDiagnosis_.measuredPowerKw),
                    buildRangeSpecification(criteria.getDeviationPct(), SolarFaultDiagnosis_.deviationPct),
                    buildRangeSpecification(criteria.getBaselinePerformanceRatioPct(), SolarFaultDiagnosis_.baselinePerformanceRatioPct),
                    buildRangeSpecification(criteria.getObservedPerformanceRatioPct(), SolarFaultDiagnosis_.observedPerformanceRatioPct),
                    buildRangeSpecification(criteria.getConfidencePct(), SolarFaultDiagnosis_.confidencePct),
                    buildStringSpecification(criteria.getSummary(), SolarFaultDiagnosis_.summary),
                    buildStringSpecification(criteria.getRecommendation(), SolarFaultDiagnosis_.recommendation),
                    buildStringSpecification(criteria.getCreatedBy(), SolarFaultDiagnosis_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), SolarFaultDiagnosis_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), SolarFaultDiagnosis_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), SolarFaultDiagnosis_.lastModifiedDate),
                    buildSpecification(criteria.getInverterId(), root ->
                        root.join(SolarFaultDiagnosis_.inverter, JoinType.LEFT).get(SolarInverter_.id)
                    ),
                    buildSpecification(criteria.getDcArrayId(), root ->
                        root.join(SolarFaultDiagnosis_.dcArray, JoinType.LEFT).get(SolarDcArray_.id)
                    )
                )
            );
        }
        return specification;
    }
}
