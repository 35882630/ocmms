package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.SolarGenerationHistory;
import com.ocmms.cmms.repository.SolarGenerationHistoryRepository;
import com.ocmms.cmms.service.criteria.SolarGenerationHistoryCriteria;
import com.ocmms.cmms.service.dto.SolarGenerationHistoryDTO;
import com.ocmms.cmms.service.mapper.SolarGenerationHistoryMapper;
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
 * Service for executing complex queries for {@link SolarGenerationHistory} entities in the database.
 * The main input is a {@link SolarGenerationHistoryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link SolarGenerationHistoryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SolarGenerationHistoryQueryService extends QueryService<SolarGenerationHistory> {

    private static final Logger LOG = LoggerFactory.getLogger(SolarGenerationHistoryQueryService.class);

    private final SolarGenerationHistoryRepository solarGenerationHistoryRepository;

    private final SolarGenerationHistoryMapper solarGenerationHistoryMapper;

    public SolarGenerationHistoryQueryService(
        SolarGenerationHistoryRepository solarGenerationHistoryRepository,
        SolarGenerationHistoryMapper solarGenerationHistoryMapper
    ) {
        this.solarGenerationHistoryRepository = solarGenerationHistoryRepository;
        this.solarGenerationHistoryMapper = solarGenerationHistoryMapper;
    }

    /**
     * Return a {@link Page} of {@link SolarGenerationHistoryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SolarGenerationHistoryDTO> findByCriteria(SolarGenerationHistoryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<SolarGenerationHistory> specification = createSpecification(criteria);
        return solarGenerationHistoryRepository.findAll(specification, page).map(solarGenerationHistoryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SolarGenerationHistoryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<SolarGenerationHistory> specification = createSpecification(criteria);
        return solarGenerationHistoryRepository.count(specification);
    }

    /**
     * Function to convert {@link SolarGenerationHistoryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<SolarGenerationHistory> createSpecification(SolarGenerationHistoryCriteria criteria) {
        Specification<SolarGenerationHistory> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(SolarGenerationHistory_.inverter, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), SolarGenerationHistory_.id),
                    buildSpecification(criteria.getPeriodType(), SolarGenerationHistory_.periodType),
                    buildRangeSpecification(criteria.getPeriodStart(), SolarGenerationHistory_.periodStart),
                    buildRangeSpecification(criteria.getPeriodEnd(), SolarGenerationHistory_.periodEnd),
                    buildRangeSpecification(criteria.getEnergyKwh(), SolarGenerationHistory_.energyKwh),
                    buildRangeSpecification(criteria.getMaxPowerKw(), SolarGenerationHistory_.maxPowerKw),
                    buildRangeSpecification(criteria.getAveragePowerKw(), SolarGenerationHistory_.averagePowerKw),
                    buildRangeSpecification(
                        criteria.getInstalledDcCapacityKwSnapshot(),
                        SolarGenerationHistory_.installedDcCapacityKwSnapshot
                    ),
                    buildRangeSpecification(criteria.getSpecificYieldKwhPerKw(), SolarGenerationHistory_.specificYieldKwhPerKw),
                    buildRangeSpecification(criteria.getPerformanceRatioPct(), SolarGenerationHistory_.performanceRatioPct),
                    buildRangeSpecification(criteria.getAvailabilityPct(), SolarGenerationHistory_.availabilityPct),
                    buildRangeSpecification(criteria.getFaultCount(), SolarGenerationHistory_.faultCount),
                    buildStringSpecification(criteria.getCreatedBy(), SolarGenerationHistory_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), SolarGenerationHistory_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), SolarGenerationHistory_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), SolarGenerationHistory_.lastModifiedDate),
                    buildSpecification(criteria.getInverterId(), root ->
                        root.join(SolarGenerationHistory_.inverter, JoinType.LEFT).get(SolarInverter_.id)
                    )
                )
            );
        }
        return specification;
    }
}
