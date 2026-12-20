package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.WaterIntensity;
import com.ocmms.cmms.repository.WaterIntensityRepository;
import com.ocmms.cmms.service.criteria.WaterIntensityCriteria;
import com.ocmms.cmms.service.dto.WaterIntensityDTO;
import com.ocmms.cmms.service.mapper.WaterIntensityMapper;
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
 * Service for executing complex queries for {@link WaterIntensity} entities in the database.
 * The main input is a {@link WaterIntensityCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link WaterIntensityDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class WaterIntensityQueryService extends QueryService<WaterIntensity> {

    private static final Logger LOG = LoggerFactory.getLogger(WaterIntensityQueryService.class);

    private final WaterIntensityRepository waterIntensityRepository;

    private final WaterIntensityMapper waterIntensityMapper;

    public WaterIntensityQueryService(WaterIntensityRepository waterIntensityRepository, WaterIntensityMapper waterIntensityMapper) {
        this.waterIntensityRepository = waterIntensityRepository;
        this.waterIntensityMapper = waterIntensityMapper;
    }

    /**
     * Return a {@link Page} of {@link WaterIntensityDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<WaterIntensityDTO> findByCriteria(WaterIntensityCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<WaterIntensity> specification = createSpecification(criteria);
        return waterIntensityRepository.findAll(specification, page).map(waterIntensityMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(WaterIntensityCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<WaterIntensity> specification = createSpecification(criteria);
        return waterIntensityRepository.count(specification);
    }

    /**
     * Function to convert {@link WaterIntensityCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<WaterIntensity> createSpecification(WaterIntensityCriteria criteria) {
        Specification<WaterIntensity> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(WaterIntensity_.plantSection, JoinType.LEFT);
                root.fetch(WaterIntensity_.uom, JoinType.LEFT);
                root.fetch(WaterIntensity_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), WaterIntensity_.id),
                    buildRangeSpecification(criteria.getResultValue(), WaterIntensity_.resultValue),
                    buildRangeSpecification(criteria.getDataRecordTime(), WaterIntensity_.dataRecordTime),
                    buildStringSpecification(criteria.getMemo(), WaterIntensity_.memo),
                    buildRangeSpecification(criteria.getPeriodStart(), WaterIntensity_.periodStart),
                    buildRangeSpecification(criteria.getPeriodEnd(), WaterIntensity_.periodEnd),
                    buildRangeSpecification(criteria.getConsumptionM3(), WaterIntensity_.consumptionM3),
                    buildRangeSpecification(criteria.getProductionQuantity(), WaterIntensity_.productionQuantity),
                    buildStringSpecification(criteria.getCreatedBy(), WaterIntensity_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), WaterIntensity_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), WaterIntensity_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), WaterIntensity_.lastModifiedDate),
                    buildSpecification(criteria.getPlantSectionId(), root ->
                        root.join(WaterIntensity_.plantSection, JoinType.LEFT).get(PlantSection_.id)
                    ),
                    buildSpecification(criteria.getUomId(), root -> root.join(WaterIntensity_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(WaterIntensity_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
