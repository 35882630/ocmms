package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.FixedAssetInventory;
import com.ocmms.cmms.repository.FixedAssetInventoryRepository;
import com.ocmms.cmms.service.criteria.FixedAssetInventoryCriteria;
import com.ocmms.cmms.service.dto.FixedAssetInventoryDTO;
import com.ocmms.cmms.service.mapper.FixedAssetInventoryMapper;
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
 * Service for executing complex queries for {@link FixedAssetInventory} entities in the database.
 * The main input is a {@link FixedAssetInventoryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link FixedAssetInventoryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class FixedAssetInventoryQueryService extends QueryService<FixedAssetInventory> {

    private static final Logger LOG = LoggerFactory.getLogger(FixedAssetInventoryQueryService.class);

    private final FixedAssetInventoryRepository fixedAssetInventoryRepository;

    private final FixedAssetInventoryMapper fixedAssetInventoryMapper;

    public FixedAssetInventoryQueryService(
        FixedAssetInventoryRepository fixedAssetInventoryRepository,
        FixedAssetInventoryMapper fixedAssetInventoryMapper
    ) {
        this.fixedAssetInventoryRepository = fixedAssetInventoryRepository;
        this.fixedAssetInventoryMapper = fixedAssetInventoryMapper;
    }

    /**
     * Return a {@link Page} of {@link FixedAssetInventoryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<FixedAssetInventoryDTO> findByCriteria(FixedAssetInventoryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<FixedAssetInventory> specification = createSpecification(criteria);
        return fixedAssetInventoryRepository.findAll(specification, page).map(fixedAssetInventoryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(FixedAssetInventoryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<FixedAssetInventory> specification = createSpecification(criteria);
        return fixedAssetInventoryRepository.count(specification);
    }

    /**
     * Function to convert {@link FixedAssetInventoryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<FixedAssetInventory> createSpecification(FixedAssetInventoryCriteria criteria) {
        Specification<FixedAssetInventory> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(FixedAssetInventory_.coordinator, JoinType.LEFT);
                root.fetch(FixedAssetInventory_.approvedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), FixedAssetInventory_.id),
                    buildStringSpecification(criteria.getInventoryCode(), FixedAssetInventory_.inventoryCode),
                    buildStringSpecification(criteria.getName(), FixedAssetInventory_.name),
                    buildSpecification(criteria.getInventoryType(), FixedAssetInventory_.inventoryType),
                    buildSpecification(criteria.getStatus(), FixedAssetInventory_.status),
                    buildRangeSpecification(criteria.getInventoryDate(), FixedAssetInventory_.inventoryDate),
                    buildRangeSpecification(criteria.getPlannedStart(), FixedAssetInventory_.plannedStart),
                    buildRangeSpecification(criteria.getPlannedFinish(), FixedAssetInventory_.plannedFinish),
                    buildRangeSpecification(criteria.getStartedAt(), FixedAssetInventory_.startedAt),
                    buildRangeSpecification(criteria.getSubmittedAt(), FixedAssetInventory_.submittedAt),
                    buildRangeSpecification(criteria.getApprovedAt(), FixedAssetInventory_.approvedAt),
                    buildRangeSpecification(criteria.getClosedAt(), FixedAssetInventory_.closedAt),
                    buildSpecification(criteria.getIncludeDisposedAssets(), FixedAssetInventory_.includeDisposedAssets),
                    buildStringSpecification(criteria.getCreatedBy(), FixedAssetInventory_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), FixedAssetInventory_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), FixedAssetInventory_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), FixedAssetInventory_.lastModifiedDate),
                    buildSpecification(criteria.getCoordinatorId(), root ->
                        root.join(FixedAssetInventory_.coordinator, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getApprovedById(), root ->
                        root.join(FixedAssetInventory_.approvedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
