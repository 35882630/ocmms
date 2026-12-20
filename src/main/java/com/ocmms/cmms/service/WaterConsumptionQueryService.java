package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.WaterConsumption;
import com.ocmms.cmms.repository.WaterConsumptionRepository;
import com.ocmms.cmms.service.criteria.WaterConsumptionCriteria;
import com.ocmms.cmms.service.dto.WaterConsumptionDTO;
import com.ocmms.cmms.service.mapper.WaterConsumptionMapper;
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
 * Service for executing complex queries for {@link WaterConsumption} entities in the database.
 * The main input is a {@link WaterConsumptionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link WaterConsumptionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class WaterConsumptionQueryService extends QueryService<WaterConsumption> {

    private static final Logger LOG = LoggerFactory.getLogger(WaterConsumptionQueryService.class);

    private final WaterConsumptionRepository waterConsumptionRepository;

    private final WaterConsumptionMapper waterConsumptionMapper;

    public WaterConsumptionQueryService(
        WaterConsumptionRepository waterConsumptionRepository,
        WaterConsumptionMapper waterConsumptionMapper
    ) {
        this.waterConsumptionRepository = waterConsumptionRepository;
        this.waterConsumptionMapper = waterConsumptionMapper;
    }

    /**
     * Return a {@link Page} of {@link WaterConsumptionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<WaterConsumptionDTO> findByCriteria(WaterConsumptionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<WaterConsumption> specification = createSpecification(criteria);
        return waterConsumptionRepository.findAll(specification, page).map(waterConsumptionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(WaterConsumptionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<WaterConsumption> specification = createSpecification(criteria);
        return waterConsumptionRepository.count(specification);
    }

    /**
     * Function to convert {@link WaterConsumptionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<WaterConsumption> createSpecification(WaterConsumptionCriteria criteria) {
        Specification<WaterConsumption> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(WaterConsumption_.meter, JoinType.LEFT);
                root.fetch(WaterConsumption_.unit, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), WaterConsumption_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), WaterConsumption_.dataRecordTime),
                    buildRangeSpecification(criteria.getPeriodStart(), WaterConsumption_.periodStart),
                    buildRangeSpecification(criteria.getPeriodEnd(), WaterConsumption_.periodEnd),
                    buildRangeSpecification(criteria.getPreviousReading(), WaterConsumption_.previousReading),
                    buildRangeSpecification(criteria.getCurrentReading(), WaterConsumption_.currentReading),
                    buildRangeSpecification(criteria.getConsumptionM3(), WaterConsumption_.consumptionM3),
                    buildSpecification(criteria.getRecordQuality(), WaterConsumption_.recordQuality),
                    buildStringSpecification(criteria.getMemo(), WaterConsumption_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), WaterConsumption_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), WaterConsumption_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), WaterConsumption_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), WaterConsumption_.lastModifiedDate),
                    buildSpecification(criteria.getMeterId(), root ->
                        root.join(WaterConsumption_.meter, JoinType.LEFT).get(UtilityMeter_.id)
                    ),
                    buildSpecification(criteria.getUnitId(), root ->
                        root.join(WaterConsumption_.unit, JoinType.LEFT).get(UnitOfMeasure_.id)
                    )
                )
            );
        }
        return specification;
    }
}
