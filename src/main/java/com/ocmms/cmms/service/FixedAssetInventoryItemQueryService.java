package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.FixedAssetInventoryItem;
import com.ocmms.cmms.repository.FixedAssetInventoryItemRepository;
import com.ocmms.cmms.service.criteria.FixedAssetInventoryItemCriteria;
import com.ocmms.cmms.service.dto.FixedAssetInventoryItemDTO;
import com.ocmms.cmms.service.mapper.FixedAssetInventoryItemMapper;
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
 * Service for executing complex queries for {@link FixedAssetInventoryItem} entities in the database.
 * The main input is a {@link FixedAssetInventoryItemCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link FixedAssetInventoryItemDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class FixedAssetInventoryItemQueryService extends QueryService<FixedAssetInventoryItem> {

    private static final Logger LOG = LoggerFactory.getLogger(FixedAssetInventoryItemQueryService.class);

    private final FixedAssetInventoryItemRepository fixedAssetInventoryItemRepository;

    private final FixedAssetInventoryItemMapper fixedAssetInventoryItemMapper;

    public FixedAssetInventoryItemQueryService(
        FixedAssetInventoryItemRepository fixedAssetInventoryItemRepository,
        FixedAssetInventoryItemMapper fixedAssetInventoryItemMapper
    ) {
        this.fixedAssetInventoryItemRepository = fixedAssetInventoryItemRepository;
        this.fixedAssetInventoryItemMapper = fixedAssetInventoryItemMapper;
    }

    /**
     * Return a {@link Page} of {@link FixedAssetInventoryItemDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<FixedAssetInventoryItemDTO> findByCriteria(FixedAssetInventoryItemCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<FixedAssetInventoryItem> specification = createSpecification(criteria);
        return fixedAssetInventoryItemRepository.findAll(specification, page).map(fixedAssetInventoryItemMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(FixedAssetInventoryItemCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<FixedAssetInventoryItem> specification = createSpecification(criteria);
        return fixedAssetInventoryItemRepository.count(specification);
    }

    /**
     * Function to convert {@link FixedAssetInventoryItemCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<FixedAssetInventoryItem> createSpecification(FixedAssetInventoryItemCriteria criteria) {
        Specification<FixedAssetInventoryItem> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(FixedAssetInventoryItem_.inventory, JoinType.LEFT);
                root.fetch(FixedAssetInventoryItem_.fixedAsset, JoinType.LEFT);
                root.fetch(FixedAssetInventoryItem_.countedBy, JoinType.LEFT);
                root.fetch(FixedAssetInventoryItem_.rfidTag, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), FixedAssetInventoryItem_.id),
                    buildRangeSpecification(criteria.getLineNumber(), FixedAssetInventoryItem_.lineNumber),
                    buildSpecification(criteria.getResultStatus(), FixedAssetInventoryItem_.resultStatus),
                    buildSpecification(criteria.getInventoryMethod(), FixedAssetInventoryItem_.inventoryMethod),
                    buildStringSpecification(criteria.getExpectedDepartment(), FixedAssetInventoryItem_.expectedDepartment),
                    buildStringSpecification(criteria.getActualDepartment(), FixedAssetInventoryItem_.actualDepartment),
                    buildStringSpecification(criteria.getExpectedLocation(), FixedAssetInventoryItem_.expectedLocation),
                    buildStringSpecification(criteria.getActualLocation(), FixedAssetInventoryItem_.actualLocation),
                    buildStringSpecification(criteria.getExpectedRoom(), FixedAssetInventoryItem_.expectedRoom),
                    buildStringSpecification(criteria.getActualRoom(), FixedAssetInventoryItem_.actualRoom),
                    buildStringSpecification(criteria.getExpectedCustodian(), FixedAssetInventoryItem_.expectedCustodian),
                    buildStringSpecification(criteria.getActualCustodian(), FixedAssetInventoryItem_.actualCustodian),
                    buildStringSpecification(criteria.getExpectedAssetStatus(), FixedAssetInventoryItem_.expectedAssetStatus),
                    buildStringSpecification(criteria.getObservedAssetCode(), FixedAssetInventoryItem_.observedAssetCode),
                    buildStringSpecification(criteria.getObservedDescription(), FixedAssetInventoryItem_.observedDescription),
                    buildStringSpecification(criteria.getObservedSerialNumber(), FixedAssetInventoryItem_.observedSerialNumber),
                    buildSpecification(criteria.getObservedCondition(), FixedAssetInventoryItem_.observedCondition),
                    buildSpecification(criteria.getLocationMatches(), FixedAssetInventoryItem_.locationMatches),
                    buildSpecification(criteria.getCustodianMatches(), FixedAssetInventoryItem_.custodianMatches),
                    buildSpecification(criteria.getConditionMatches(), FixedAssetInventoryItem_.conditionMatches),
                    buildSpecification(criteria.getTagVerified(), FixedAssetInventoryItem_.tagVerified),
                    buildRangeSpecification(criteria.getCountedAt(), FixedAssetInventoryItem_.countedAt),
                    buildStringSpecification(criteria.getCreatedBy(), FixedAssetInventoryItem_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), FixedAssetInventoryItem_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), FixedAssetInventoryItem_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), FixedAssetInventoryItem_.lastModifiedDate),
                    buildSpecification(criteria.getInventoryId(), root ->
                        root.join(FixedAssetInventoryItem_.inventory, JoinType.LEFT).get(FixedAssetInventory_.id)
                    ),
                    buildSpecification(criteria.getFixedAssetId(), root ->
                        root.join(FixedAssetInventoryItem_.fixedAsset, JoinType.LEFT).get(FixedAsset_.id)
                    ),
                    buildSpecification(criteria.getCountedById(), root ->
                        root.join(FixedAssetInventoryItem_.countedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getRfidTagId(), root ->
                        root.join(FixedAssetInventoryItem_.rfidTag, JoinType.LEFT).get(RfidTag_.id)
                    )
                )
            );
        }
        return specification;
    }
}
