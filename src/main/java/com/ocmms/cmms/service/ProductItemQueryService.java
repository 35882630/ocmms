package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProductItem;
import com.ocmms.cmms.repository.ProductItemRepository;
import com.ocmms.cmms.service.criteria.ProductItemCriteria;
import com.ocmms.cmms.service.dto.ProductItemDTO;
import com.ocmms.cmms.service.mapper.ProductItemMapper;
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
 * Service for executing complex queries for {@link ProductItem} entities in the database.
 * The main input is a {@link ProductItemCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProductItemDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProductItemQueryService extends QueryService<ProductItem> {

    private static final Logger LOG = LoggerFactory.getLogger(ProductItemQueryService.class);

    private final ProductItemRepository productItemRepository;

    private final ProductItemMapper productItemMapper;

    public ProductItemQueryService(ProductItemRepository productItemRepository, ProductItemMapper productItemMapper) {
        this.productItemRepository = productItemRepository;
        this.productItemMapper = productItemMapper;
    }

    /**
     * Return a {@link Page} of {@link ProductItemDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProductItemDTO> findByCriteria(ProductItemCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProductItem> specification = createSpecification(criteria);
        return productItemRepository.findAll(specification, page).map(productItemMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProductItemCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProductItem> specification = createSpecification(criteria);
        return productItemRepository.count(specification);
    }

    /**
     * Function to convert {@link ProductItemCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProductItem> createSpecification(ProductItemCriteria criteria) {
        Specification<ProductItem> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProductItem_.uom, JoinType.LEFT);
                root.fetch(ProductItem_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProductItem_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), ProductItem_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), ProductItem_.resultValue),
                    buildStringSpecification(criteria.getMemo(), ProductItem_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), ProductItem_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProductItem_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProductItem_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProductItem_.lastModifiedDate),
                    buildSpecification(criteria.getUomId(), root -> root.join(ProductItem_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(ProductItem_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
