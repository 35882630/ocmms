package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProcessOrder;
import com.ocmms.cmms.repository.ProcessOrderRepository;
import com.ocmms.cmms.service.criteria.ProcessOrderCriteria;
import com.ocmms.cmms.service.dto.ProcessOrderDTO;
import com.ocmms.cmms.service.mapper.ProcessOrderMapper;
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
 * Service for executing complex queries for {@link ProcessOrder} entities in the database.
 * The main input is a {@link ProcessOrderCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProcessOrderDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProcessOrderQueryService extends QueryService<ProcessOrder> {

    private static final Logger LOG = LoggerFactory.getLogger(ProcessOrderQueryService.class);

    private final ProcessOrderRepository processOrderRepository;

    private final ProcessOrderMapper processOrderMapper;

    public ProcessOrderQueryService(ProcessOrderRepository processOrderRepository, ProcessOrderMapper processOrderMapper) {
        this.processOrderRepository = processOrderRepository;
        this.processOrderMapper = processOrderMapper;
    }

    /**
     * Return a {@link Page} of {@link ProcessOrderDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProcessOrderDTO> findByCriteria(ProcessOrderCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProcessOrder> specification = createSpecification(criteria);
        return processOrderRepository.findAll(specification, page).map(processOrderMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProcessOrderCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProcessOrder> specification = createSpecification(criteria);
        return processOrderRepository.count(specification);
    }

    /**
     * Function to convert {@link ProcessOrderCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProcessOrder> createSpecification(ProcessOrderCriteria criteria) {
        Specification<ProcessOrder> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProcessOrder_.unitOfMeasure, JoinType.LEFT);
                root.fetch(ProcessOrder_.customer, JoinType.LEFT);
                root.fetch(ProcessOrder_.productLabelTemplate, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProcessOrder_.id),
                    buildStringSpecification(criteria.getProcessOrder(), ProcessOrder_.processOrder),
                    buildStringSpecification(criteria.getRecipeGroup(), ProcessOrder_.recipeGroup),
                    buildStringSpecification(criteria.getRecipeGroupDesc(), ProcessOrder_.recipeGroupDesc),
                    buildStringSpecification(criteria.getProductMaterial(), ProcessOrder_.productMaterial),
                    buildStringSpecification(criteria.getProductMaterialDesc(), ProcessOrder_.productMaterialDesc),
                    buildStringSpecification(criteria.getProductBatch(), ProcessOrder_.productBatch),
                    buildStringSpecification(criteria.getGrade(), ProcessOrder_.grade),
                    buildStringSpecification(criteria.getColor(), ProcessOrder_.color),
                    buildStringSpecification(criteria.getMrpController(), ProcessOrder_.mrpController),
                    buildRangeSpecification(criteria.getQuantity(), ProcessOrder_.quantity),
                    buildStringSpecification(criteria.getTrademark(), ProcessOrder_.trademark),
                    buildStringSpecification(criteria.getMemo(), ProcessOrder_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), ProcessOrder_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProcessOrder_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProcessOrder_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProcessOrder_.lastModifiedDate),
                    buildSpecification(criteria.getUnitOfMeasureId(), root ->
                        root.join(ProcessOrder_.unitOfMeasure, JoinType.LEFT).get(UnitOfMeasure_.id)
                    ),
                    buildSpecification(criteria.getCustomerId(), root ->
                        root.join(ProcessOrder_.customer, JoinType.LEFT).get(Organization_.id)
                    ),
                    buildSpecification(criteria.getProductLabelTemplateId(), root ->
                        root.join(ProcessOrder_.productLabelTemplate, JoinType.LEFT).get(ProductLabelTemplate_.id)
                    )
                )
            );
        }
        return specification;
    }
}
