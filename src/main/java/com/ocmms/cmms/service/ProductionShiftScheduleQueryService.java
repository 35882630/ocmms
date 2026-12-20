package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProductionShiftSchedule;
import com.ocmms.cmms.repository.ProductionShiftScheduleRepository;
import com.ocmms.cmms.service.criteria.ProductionShiftScheduleCriteria;
import com.ocmms.cmms.service.dto.ProductionShiftScheduleDTO;
import com.ocmms.cmms.service.mapper.ProductionShiftScheduleMapper;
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
 * Service for executing complex queries for {@link ProductionShiftSchedule} entities in the database.
 * The main input is a {@link ProductionShiftScheduleCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProductionShiftScheduleDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProductionShiftScheduleQueryService extends QueryService<ProductionShiftSchedule> {

    private static final Logger LOG = LoggerFactory.getLogger(ProductionShiftScheduleQueryService.class);

    private final ProductionShiftScheduleRepository productionShiftScheduleRepository;

    private final ProductionShiftScheduleMapper productionShiftScheduleMapper;

    public ProductionShiftScheduleQueryService(
        ProductionShiftScheduleRepository productionShiftScheduleRepository,
        ProductionShiftScheduleMapper productionShiftScheduleMapper
    ) {
        this.productionShiftScheduleRepository = productionShiftScheduleRepository;
        this.productionShiftScheduleMapper = productionShiftScheduleMapper;
    }

    /**
     * Return a {@link Page} of {@link ProductionShiftScheduleDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProductionShiftScheduleDTO> findByCriteria(ProductionShiftScheduleCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProductionShiftSchedule> specification = createSpecification(criteria);
        return productionShiftScheduleRepository.findAll(specification, page).map(productionShiftScheduleMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProductionShiftScheduleCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProductionShiftSchedule> specification = createSpecification(criteria);
        return productionShiftScheduleRepository.count(specification);
    }

    /**
     * Function to convert {@link ProductionShiftScheduleCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProductionShiftSchedule> createSpecification(ProductionShiftScheduleCriteria criteria) {
        Specification<ProductionShiftSchedule> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProductionShiftSchedule_.workShift, JoinType.LEFT);
                root.fetch(ProductionShiftSchedule_.plantSection, JoinType.LEFT);
                root.fetch(ProductionShiftSchedule_.processOrder, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProductionShiftSchedule_.id),
                    buildStringSpecification(criteria.getScheduleCode(), ProductionShiftSchedule_.scheduleCode),
                    buildRangeSpecification(criteria.getWorkDate(), ProductionShiftSchedule_.workDate),
                    buildRangeSpecification(criteria.getPlannedStart(), ProductionShiftSchedule_.plannedStart),
                    buildRangeSpecification(criteria.getPlannedEnd(), ProductionShiftSchedule_.plannedEnd),
                    buildRangeSpecification(criteria.getPlannedQuantity(), ProductionShiftSchedule_.plannedQuantity),
                    buildSpecification(criteria.getStatus(), ProductionShiftSchedule_.status),
                    buildStringSpecification(criteria.getMemo(), ProductionShiftSchedule_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), ProductionShiftSchedule_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProductionShiftSchedule_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProductionShiftSchedule_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProductionShiftSchedule_.lastModifiedDate),
                    buildSpecification(criteria.getWorkShiftId(), root ->
                        root.join(ProductionShiftSchedule_.workShift, JoinType.LEFT).get(WorkShift_.id)
                    ),
                    buildSpecification(criteria.getPlantSectionId(), root ->
                        root.join(ProductionShiftSchedule_.plantSection, JoinType.LEFT).get(PlantSection_.id)
                    ),
                    buildSpecification(criteria.getProcessOrderId(), root ->
                        root.join(ProductionShiftSchedule_.processOrder, JoinType.LEFT).get(ProcessOrder_.id)
                    )
                )
            );
        }
        return specification;
    }
}
