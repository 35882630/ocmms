package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProductionRecord;
import com.ocmms.cmms.repository.ProductionRecordRepository;
import com.ocmms.cmms.service.criteria.ProductionRecordCriteria;
import com.ocmms.cmms.service.dto.ProductionRecordDTO;
import com.ocmms.cmms.service.mapper.ProductionRecordMapper;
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
 * Service for executing complex queries for {@link ProductionRecord} entities in the database.
 * The main input is a {@link ProductionRecordCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProductionRecordDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProductionRecordQueryService extends QueryService<ProductionRecord> {

    private static final Logger LOG = LoggerFactory.getLogger(ProductionRecordQueryService.class);

    private final ProductionRecordRepository productionRecordRepository;

    private final ProductionRecordMapper productionRecordMapper;

    public ProductionRecordQueryService(
        ProductionRecordRepository productionRecordRepository,
        ProductionRecordMapper productionRecordMapper
    ) {
        this.productionRecordRepository = productionRecordRepository;
        this.productionRecordMapper = productionRecordMapper;
    }

    /**
     * Return a {@link Page} of {@link ProductionRecordDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProductionRecordDTO> findByCriteria(ProductionRecordCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProductionRecord> specification = createSpecification(criteria);
        return productionRecordRepository.findAll(specification, page).map(productionRecordMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProductionRecordCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProductionRecord> specification = createSpecification(criteria);
        return productionRecordRepository.count(specification);
    }

    /**
     * Function to convert {@link ProductionRecordCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProductionRecord> createSpecification(ProductionRecordCriteria criteria) {
        Specification<ProductionRecord> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProductionRecord_.productionShiftSchedule, JoinType.LEFT);
                root.fetch(ProductionRecord_.plantSection, JoinType.LEFT);
                root.fetch(ProductionRecord_.unit, JoinType.LEFT);
                root.fetch(ProductionRecord_.processOrder, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProductionRecord_.id),
                    buildStringSpecification(criteria.getRecordCode(), ProductionRecord_.recordCode),
                    buildRangeSpecification(criteria.getPeriodStart(), ProductionRecord_.periodStart),
                    buildRangeSpecification(criteria.getPeriodEnd(), ProductionRecord_.periodEnd),
                    buildSpecification(criteria.getProductionType(), ProductionRecord_.productionType),
                    buildStringSpecification(criteria.getProductCode(), ProductionRecord_.productCode),
                    buildStringSpecification(criteria.getProductName(), ProductionRecord_.productName),
                    buildRangeSpecification(criteria.getProducedQuantity(), ProductionRecord_.producedQuantity),
                    buildRangeSpecification(criteria.getGoodQuantity(), ProductionRecord_.goodQuantity),
                    buildRangeSpecification(criteria.getScrapQuantity(), ProductionRecord_.scrapQuantity),
                    buildRangeSpecification(criteria.getRecordedAt(), ProductionRecord_.recordedAt),
                    buildStringSpecification(criteria.getMemo(), ProductionRecord_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), ProductionRecord_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProductionRecord_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProductionRecord_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProductionRecord_.lastModifiedDate),
                    buildSpecification(criteria.getProductionShiftScheduleId(), root ->
                        root.join(ProductionRecord_.productionShiftSchedule, JoinType.LEFT).get(ProductionShiftSchedule_.id)
                    ),
                    buildSpecification(criteria.getPlantSectionId(), root ->
                        root.join(ProductionRecord_.plantSection, JoinType.LEFT).get(PlantSection_.id)
                    ),
                    buildSpecification(criteria.getUnitId(), root ->
                        root.join(ProductionRecord_.unit, JoinType.LEFT).get(UnitOfMeasure_.id)
                    ),
                    buildSpecification(criteria.getProcessOrderId(), root ->
                        root.join(ProductionRecord_.processOrder, JoinType.LEFT).get(ProcessOrder_.id)
                    )
                )
            );
        }
        return specification;
    }
}
