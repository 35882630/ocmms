package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ElectricityIntensity;
import com.ocmms.cmms.repository.ElectricityIntensityRepository;
import com.ocmms.cmms.service.criteria.ElectricityIntensityCriteria;
import com.ocmms.cmms.service.dto.ElectricityIntensityDTO;
import com.ocmms.cmms.service.mapper.ElectricityIntensityMapper;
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
 * Service for executing complex queries for {@link ElectricityIntensity} entities in the database.
 * The main input is a {@link ElectricityIntensityCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ElectricityIntensityDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ElectricityIntensityQueryService extends QueryService<ElectricityIntensity> {

    private static final Logger LOG = LoggerFactory.getLogger(ElectricityIntensityQueryService.class);

    private final ElectricityIntensityRepository electricityIntensityRepository;

    private final ElectricityIntensityMapper electricityIntensityMapper;

    public ElectricityIntensityQueryService(
        ElectricityIntensityRepository electricityIntensityRepository,
        ElectricityIntensityMapper electricityIntensityMapper
    ) {
        this.electricityIntensityRepository = electricityIntensityRepository;
        this.electricityIntensityMapper = electricityIntensityMapper;
    }

    /**
     * Return a {@link Page} of {@link ElectricityIntensityDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ElectricityIntensityDTO> findByCriteria(ElectricityIntensityCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ElectricityIntensity> specification = createSpecification(criteria);
        return electricityIntensityRepository.findAll(specification, page).map(electricityIntensityMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ElectricityIntensityCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ElectricityIntensity> specification = createSpecification(criteria);
        return electricityIntensityRepository.count(specification);
    }

    /**
     * Function to convert {@link ElectricityIntensityCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ElectricityIntensity> createSpecification(ElectricityIntensityCriteria criteria) {
        Specification<ElectricityIntensity> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ElectricityIntensity_.plantSection, JoinType.LEFT);
                root.fetch(ElectricityIntensity_.uom, JoinType.LEFT);
                root.fetch(ElectricityIntensity_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ElectricityIntensity_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), ElectricityIntensity_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), ElectricityIntensity_.resultValue),
                    buildStringSpecification(criteria.getMemo(), ElectricityIntensity_.memo),
                    buildRangeSpecification(criteria.getPeriodStart(), ElectricityIntensity_.periodStart),
                    buildRangeSpecification(criteria.getPeriodEnd(), ElectricityIntensity_.periodEnd),
                    buildRangeSpecification(criteria.getConsumptionKwh(), ElectricityIntensity_.consumptionKwh),
                    buildRangeSpecification(criteria.getProductionQuantity(), ElectricityIntensity_.productionQuantity),
                    buildStringSpecification(criteria.getCreatedBy(), ElectricityIntensity_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ElectricityIntensity_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ElectricityIntensity_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ElectricityIntensity_.lastModifiedDate),
                    buildSpecification(criteria.getPlantSectionId(), root ->
                        root.join(ElectricityIntensity_.plantSection, JoinType.LEFT).get(PlantSection_.id)
                    ),
                    buildSpecification(criteria.getUomId(), root ->
                        root.join(ElectricityIntensity_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)
                    ),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(ElectricityIntensity_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
