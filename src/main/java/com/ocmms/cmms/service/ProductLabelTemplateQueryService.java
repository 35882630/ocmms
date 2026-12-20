package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProductLabelTemplate;
import com.ocmms.cmms.repository.ProductLabelTemplateRepository;
import com.ocmms.cmms.service.criteria.ProductLabelTemplateCriteria;
import com.ocmms.cmms.service.dto.ProductLabelTemplateDTO;
import com.ocmms.cmms.service.mapper.ProductLabelTemplateMapper;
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
 * Service for executing complex queries for {@link ProductLabelTemplate} entities in the database.
 * The main input is a {@link ProductLabelTemplateCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProductLabelTemplateDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProductLabelTemplateQueryService extends QueryService<ProductLabelTemplate> {

    private static final Logger LOG = LoggerFactory.getLogger(ProductLabelTemplateQueryService.class);

    private final ProductLabelTemplateRepository productLabelTemplateRepository;

    private final ProductLabelTemplateMapper productLabelTemplateMapper;

    public ProductLabelTemplateQueryService(
        ProductLabelTemplateRepository productLabelTemplateRepository,
        ProductLabelTemplateMapper productLabelTemplateMapper
    ) {
        this.productLabelTemplateRepository = productLabelTemplateRepository;
        this.productLabelTemplateMapper = productLabelTemplateMapper;
    }

    /**
     * Return a {@link Page} of {@link ProductLabelTemplateDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProductLabelTemplateDTO> findByCriteria(ProductLabelTemplateCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProductLabelTemplate> specification = createSpecification(criteria);
        return productLabelTemplateRepository.findAll(specification, page).map(productLabelTemplateMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProductLabelTemplateCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProductLabelTemplate> specification = createSpecification(criteria);
        return productLabelTemplateRepository.count(specification);
    }

    /**
     * Function to convert {@link ProductLabelTemplateCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProductLabelTemplate> createSpecification(ProductLabelTemplateCriteria criteria) {
        Specification<ProductLabelTemplate> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProductLabelTemplate_.developedBy, JoinType.LEFT);
                root.fetch(ProductLabelTemplate_.approvedBy, JoinType.LEFT);
                root.fetch(ProductLabelTemplate_.organization, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProductLabelTemplate_.id),
                    buildStringSpecification(criteria.getLabelTextFirstLine(), ProductLabelTemplate_.labelTextFirstLine),
                    buildStringSpecification(criteria.getLabelTextSecondLine(), ProductLabelTemplate_.labelTextSecondLine),
                    buildStringSpecification(criteria.getLabelBarcodeText(), ProductLabelTemplate_.labelBarcodeText),
                    buildStringSpecification(criteria.getLabelDesc(), ProductLabelTemplate_.labelDesc),
                    buildStringSpecification(criteria.getCode(), ProductLabelTemplate_.code),
                    buildStringSpecification(criteria.getMemo(), ProductLabelTemplate_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), ProductLabelTemplate_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProductLabelTemplate_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProductLabelTemplate_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProductLabelTemplate_.lastModifiedDate),
                    buildSpecification(criteria.getDevelopedById(), root ->
                        root.join(ProductLabelTemplate_.developedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getApprovedById(), root ->
                        root.join(ProductLabelTemplate_.approvedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getOrganizationId(), root ->
                        root.join(ProductLabelTemplate_.organization, JoinType.LEFT).get(Organization_.id)
                    )
                )
            );
        }
        return specification;
    }
}
