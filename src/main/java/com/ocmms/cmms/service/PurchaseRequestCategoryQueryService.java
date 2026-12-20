package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.PurchaseRequestCategory;
import com.ocmms.cmms.repository.PurchaseRequestCategoryRepository;
import com.ocmms.cmms.service.criteria.PurchaseRequestCategoryCriteria;
import com.ocmms.cmms.service.dto.PurchaseRequestCategoryDTO;
import com.ocmms.cmms.service.mapper.PurchaseRequestCategoryMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link PurchaseRequestCategory} entities in the database.
 * The main input is a {@link PurchaseRequestCategoryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link PurchaseRequestCategoryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PurchaseRequestCategoryQueryService extends QueryService<PurchaseRequestCategory> {

    private static final Logger LOG = LoggerFactory.getLogger(PurchaseRequestCategoryQueryService.class);

    private final PurchaseRequestCategoryRepository purchaseRequestCategoryRepository;

    private final PurchaseRequestCategoryMapper purchaseRequestCategoryMapper;

    public PurchaseRequestCategoryQueryService(
        PurchaseRequestCategoryRepository purchaseRequestCategoryRepository,
        PurchaseRequestCategoryMapper purchaseRequestCategoryMapper
    ) {
        this.purchaseRequestCategoryRepository = purchaseRequestCategoryRepository;
        this.purchaseRequestCategoryMapper = purchaseRequestCategoryMapper;
    }

    /**
     * Return a {@link Page} of {@link PurchaseRequestCategoryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PurchaseRequestCategoryDTO> findByCriteria(PurchaseRequestCategoryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<PurchaseRequestCategory> specification = createSpecification(criteria);
        return purchaseRequestCategoryRepository.findAll(specification, page).map(purchaseRequestCategoryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PurchaseRequestCategoryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<PurchaseRequestCategory> specification = createSpecification(criteria);
        return purchaseRequestCategoryRepository.count(specification);
    }

    /**
     * Function to convert {@link PurchaseRequestCategoryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<PurchaseRequestCategory> createSpecification(PurchaseRequestCategoryCriteria criteria) {
        Specification<PurchaseRequestCategory> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), PurchaseRequestCategory_.id),
                    buildStringSpecification(criteria.getCode(), PurchaseRequestCategory_.code),
                    buildStringSpecification(criteria.getDescription(), PurchaseRequestCategory_.description),
                    buildStringSpecification(criteria.getCreatedBy(), PurchaseRequestCategory_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), PurchaseRequestCategory_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), PurchaseRequestCategory_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), PurchaseRequestCategory_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
