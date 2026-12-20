package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProductGrade;
import com.ocmms.cmms.repository.ProductGradeRepository;
import com.ocmms.cmms.service.criteria.ProductGradeCriteria;
import com.ocmms.cmms.service.dto.ProductGradeDTO;
import com.ocmms.cmms.service.mapper.ProductGradeMapper;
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
 * Service for executing complex queries for {@link ProductGrade} entities in the database.
 * The main input is a {@link ProductGradeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProductGradeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProductGradeQueryService extends QueryService<ProductGrade> {

    private static final Logger LOG = LoggerFactory.getLogger(ProductGradeQueryService.class);

    private final ProductGradeRepository productGradeRepository;

    private final ProductGradeMapper productGradeMapper;

    public ProductGradeQueryService(ProductGradeRepository productGradeRepository, ProductGradeMapper productGradeMapper) {
        this.productGradeRepository = productGradeRepository;
        this.productGradeMapper = productGradeMapper;
    }

    /**
     * Return a {@link Page} of {@link ProductGradeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProductGradeDTO> findByCriteria(ProductGradeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProductGrade> specification = createSpecification(criteria);
        return productGradeRepository.findAll(specification, page).map(productGradeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProductGradeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProductGrade> specification = createSpecification(criteria);
        return productGradeRepository.count(specification);
    }

    /**
     * Function to convert {@link ProductGradeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProductGrade> createSpecification(ProductGradeCriteria criteria) {
        Specification<ProductGrade> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProductGrade_.uom, JoinType.LEFT);
                root.fetch(ProductGrade_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProductGrade_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), ProductGrade_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), ProductGrade_.resultValue),
                    buildStringSpecification(criteria.getMemo(), ProductGrade_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), ProductGrade_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProductGrade_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProductGrade_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProductGrade_.lastModifiedDate),
                    buildSpecification(criteria.getUomId(), root -> root.join(ProductGrade_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(ProductGrade_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
