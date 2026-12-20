package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ElectricityConsumption;
import com.ocmms.cmms.repository.ElectricityConsumptionRepository;
import com.ocmms.cmms.service.criteria.ElectricityConsumptionCriteria;
import com.ocmms.cmms.service.dto.ElectricityConsumptionDTO;
import com.ocmms.cmms.service.mapper.ElectricityConsumptionMapper;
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
 * Service for executing complex queries for {@link ElectricityConsumption} entities in the database.
 * The main input is a {@link ElectricityConsumptionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ElectricityConsumptionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ElectricityConsumptionQueryService extends QueryService<ElectricityConsumption> {

    private static final Logger LOG = LoggerFactory.getLogger(ElectricityConsumptionQueryService.class);

    private final ElectricityConsumptionRepository electricityConsumptionRepository;

    private final ElectricityConsumptionMapper electricityConsumptionMapper;

    public ElectricityConsumptionQueryService(
        ElectricityConsumptionRepository electricityConsumptionRepository,
        ElectricityConsumptionMapper electricityConsumptionMapper
    ) {
        this.electricityConsumptionRepository = electricityConsumptionRepository;
        this.electricityConsumptionMapper = electricityConsumptionMapper;
    }

    /**
     * Return a {@link Page} of {@link ElectricityConsumptionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ElectricityConsumptionDTO> findByCriteria(ElectricityConsumptionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ElectricityConsumption> specification = createSpecification(criteria);
        return electricityConsumptionRepository.findAll(specification, page).map(electricityConsumptionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ElectricityConsumptionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ElectricityConsumption> specification = createSpecification(criteria);
        return electricityConsumptionRepository.count(specification);
    }

    /**
     * Function to convert {@link ElectricityConsumptionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ElectricityConsumption> createSpecification(ElectricityConsumptionCriteria criteria) {
        Specification<ElectricityConsumption> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ElectricityConsumption_.meter, JoinType.LEFT);
                root.fetch(ElectricityConsumption_.plantSection, JoinType.LEFT);
                root.fetch(ElectricityConsumption_.uom, JoinType.LEFT);
                root.fetch(ElectricityConsumption_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ElectricityConsumption_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), ElectricityConsumption_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), ElectricityConsumption_.resultValue),
                    buildStringSpecification(criteria.getMemo(), ElectricityConsumption_.memo),
                    buildSpecification(criteria.getElectricityType(), ElectricityConsumption_.electricityType),
                    buildRangeSpecification(criteria.getPeriodStart(), ElectricityConsumption_.periodStart),
                    buildRangeSpecification(criteria.getPeriodEnd(), ElectricityConsumption_.periodEnd),
                    buildRangeSpecification(criteria.getPreviousReading(), ElectricityConsumption_.previousReading),
                    buildRangeSpecification(criteria.getCurrentReading(), ElectricityConsumption_.currentReading),
                    buildRangeSpecification(criteria.getConsumptionKwh(), ElectricityConsumption_.consumptionKwh),
                    buildSpecification(criteria.getRecordQuality(), ElectricityConsumption_.recordQuality),
                    buildStringSpecification(criteria.getCreatedBy(), ElectricityConsumption_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ElectricityConsumption_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ElectricityConsumption_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ElectricityConsumption_.lastModifiedDate),
                    buildSpecification(criteria.getMeterId(), root ->
                        root.join(ElectricityConsumption_.meter, JoinType.LEFT).get(UtilityMeter_.id)
                    ),
                    buildSpecification(criteria.getPlantSectionId(), root ->
                        root.join(ElectricityConsumption_.plantSection, JoinType.LEFT).get(PlantSection_.id)
                    ),
                    buildSpecification(criteria.getUomId(), root ->
                        root.join(ElectricityConsumption_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)
                    ),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(ElectricityConsumption_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
