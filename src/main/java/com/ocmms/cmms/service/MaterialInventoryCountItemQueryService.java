package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MaterialInventoryCountItem;
import com.ocmms.cmms.repository.MaterialInventoryCountItemRepository;
import com.ocmms.cmms.service.criteria.MaterialInventoryCountItemCriteria;
import com.ocmms.cmms.service.dto.MaterialInventoryCountItemDTO;
import com.ocmms.cmms.service.mapper.MaterialInventoryCountItemMapper;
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
 * Service for executing complex queries for {@link MaterialInventoryCountItem} entities in the database.
 * The main input is a {@link MaterialInventoryCountItemCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MaterialInventoryCountItemDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MaterialInventoryCountItemQueryService extends QueryService<MaterialInventoryCountItem> {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInventoryCountItemQueryService.class);

    private final MaterialInventoryCountItemRepository materialInventoryCountItemRepository;

    private final MaterialInventoryCountItemMapper materialInventoryCountItemMapper;

    public MaterialInventoryCountItemQueryService(
        MaterialInventoryCountItemRepository materialInventoryCountItemRepository,
        MaterialInventoryCountItemMapper materialInventoryCountItemMapper
    ) {
        this.materialInventoryCountItemRepository = materialInventoryCountItemRepository;
        this.materialInventoryCountItemMapper = materialInventoryCountItemMapper;
    }

    /**
     * Return a {@link Page} of {@link MaterialInventoryCountItemDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MaterialInventoryCountItemDTO> findByCriteria(MaterialInventoryCountItemCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MaterialInventoryCountItem> specification = createSpecification(criteria);
        return materialInventoryCountItemRepository.findAll(specification, page).map(materialInventoryCountItemMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MaterialInventoryCountItemCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MaterialInventoryCountItem> specification = createSpecification(criteria);
        return materialInventoryCountItemRepository.count(specification);
    }

    /**
     * Function to convert {@link MaterialInventoryCountItemCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MaterialInventoryCountItem> createSpecification(MaterialInventoryCountItemCriteria criteria) {
        Specification<MaterialInventoryCountItem> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(MaterialInventoryCountItem_.materialInventoryCount, JoinType.LEFT);
                root.fetch(MaterialInventoryCountItem_.materialInventory, JoinType.LEFT);
                root.fetch(MaterialInventoryCountItem_.countedBy, JoinType.LEFT);
                root.fetch(MaterialInventoryCountItem_.confirmedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MaterialInventoryCountItem_.id),
                    buildRangeSpecification(criteria.getLineNumber(), MaterialInventoryCountItem_.lineNumber),
                    buildSpecification(criteria.getResultStatus(), MaterialInventoryCountItem_.resultStatus),
                    buildSpecification(criteria.getInventoryMethod(), MaterialInventoryCountItem_.inventoryMethod),
                    buildStringSpecification(criteria.getExpectedDepartment(), MaterialInventoryCountItem_.expectedDepartment),
                    buildStringSpecification(criteria.getActualDepartment(), MaterialInventoryCountItem_.actualDepartment),
                    buildStringSpecification(criteria.getExpectedLocation(), MaterialInventoryCountItem_.expectedLocation),
                    buildStringSpecification(criteria.getActualLocation(), MaterialInventoryCountItem_.actualLocation),
                    buildStringSpecification(criteria.getExpectedRoom(), MaterialInventoryCountItem_.expectedRoom),
                    buildStringSpecification(criteria.getActualRoom(), MaterialInventoryCountItem_.actualRoom),
                    buildStringSpecification(criteria.getExpectedCustodian(), MaterialInventoryCountItem_.expectedCustodian),
                    buildStringSpecification(criteria.getActualCustodian(), MaterialInventoryCountItem_.actualCustodian),
                    buildStringSpecification(criteria.getExpectedMaterialStatus(), MaterialInventoryCountItem_.expectedMaterialStatus),
                    buildStringSpecification(criteria.getObservedMaterialCode(), MaterialInventoryCountItem_.observedMaterialCode),
                    buildStringSpecification(criteria.getObservedDescription(), MaterialInventoryCountItem_.observedDescription),
                    buildStringSpecification(criteria.getObservedSerialNumber(), MaterialInventoryCountItem_.observedSerialNumber),
                    buildSpecification(criteria.getObservedCondition(), MaterialInventoryCountItem_.observedCondition),
                    buildSpecification(criteria.getLocationMatches(), MaterialInventoryCountItem_.locationMatches),
                    buildSpecification(criteria.getCustodianMatches(), MaterialInventoryCountItem_.custodianMatches),
                    buildSpecification(criteria.getConditionMatches(), MaterialInventoryCountItem_.conditionMatches),
                    buildSpecification(criteria.getTagVerified(), MaterialInventoryCountItem_.tagVerified),
                    buildRangeSpecification(criteria.getCountedAt(), MaterialInventoryCountItem_.countedAt),
                    buildStringSpecification(criteria.getNotes(), MaterialInventoryCountItem_.notes),
                    buildStringSpecification(criteria.getCreatedBy(), MaterialInventoryCountItem_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), MaterialInventoryCountItem_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), MaterialInventoryCountItem_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), MaterialInventoryCountItem_.lastModifiedDate),
                    buildSpecification(criteria.getMaterialInventoryCountId(), root ->
                        root.join(MaterialInventoryCountItem_.materialInventoryCount, JoinType.LEFT).get(MaterialInventoryCount_.id)
                    ),
                    buildSpecification(criteria.getMaterialInventoryId(), root ->
                        root.join(MaterialInventoryCountItem_.materialInventory, JoinType.LEFT).get(MaterialInventory_.id)
                    ),
                    buildSpecification(criteria.getCountedById(), root ->
                        root.join(MaterialInventoryCountItem_.countedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getConfirmedById(), root ->
                        root.join(MaterialInventoryCountItem_.confirmedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
