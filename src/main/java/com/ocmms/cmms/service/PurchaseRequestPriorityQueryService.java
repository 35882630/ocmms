package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.PurchaseRequestPriority;
import com.ocmms.cmms.repository.PurchaseRequestPriorityRepository;
import com.ocmms.cmms.service.criteria.PurchaseRequestPriorityCriteria;
import com.ocmms.cmms.service.dto.PurchaseRequestPriorityDTO;
import com.ocmms.cmms.service.mapper.PurchaseRequestPriorityMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link PurchaseRequestPriority} entities in the database.
 * The main input is a {@link PurchaseRequestPriorityCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link PurchaseRequestPriorityDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PurchaseRequestPriorityQueryService extends QueryService<PurchaseRequestPriority> {

    private static final Logger LOG = LoggerFactory.getLogger(PurchaseRequestPriorityQueryService.class);

    private final PurchaseRequestPriorityRepository purchaseRequestPriorityRepository;

    private final PurchaseRequestPriorityMapper purchaseRequestPriorityMapper;

    public PurchaseRequestPriorityQueryService(
        PurchaseRequestPriorityRepository purchaseRequestPriorityRepository,
        PurchaseRequestPriorityMapper purchaseRequestPriorityMapper
    ) {
        this.purchaseRequestPriorityRepository = purchaseRequestPriorityRepository;
        this.purchaseRequestPriorityMapper = purchaseRequestPriorityMapper;
    }

    /**
     * Return a {@link Page} of {@link PurchaseRequestPriorityDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PurchaseRequestPriorityDTO> findByCriteria(PurchaseRequestPriorityCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<PurchaseRequestPriority> specification = createSpecification(criteria);
        return purchaseRequestPriorityRepository.findAll(specification, page).map(purchaseRequestPriorityMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PurchaseRequestPriorityCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<PurchaseRequestPriority> specification = createSpecification(criteria);
        return purchaseRequestPriorityRepository.count(specification);
    }

    /**
     * Function to convert {@link PurchaseRequestPriorityCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<PurchaseRequestPriority> createSpecification(PurchaseRequestPriorityCriteria criteria) {
        Specification<PurchaseRequestPriority> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), PurchaseRequestPriority_.id),
                    buildStringSpecification(criteria.getCode(), PurchaseRequestPriority_.code),
                    buildStringSpecification(criteria.getDescription(), PurchaseRequestPriority_.description),
                    buildStringSpecification(criteria.getCreatedBy(), PurchaseRequestPriority_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), PurchaseRequestPriority_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), PurchaseRequestPriority_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), PurchaseRequestPriority_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
