package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.repository.MaterialInventoryRepository;
import com.ocmms.cmms.service.criteria.MaterialInventoryCriteria;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.mapper.MaterialInventoryMapper;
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
 * Service for executing complex queries for {@link MaterialInventory} entities in the database.
 * The main input is a {@link MaterialInventoryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MaterialInventoryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MaterialInventoryQueryService extends QueryService<MaterialInventory> {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInventoryQueryService.class);

    private final MaterialInventoryRepository materialInventoryRepository;

    private final MaterialInventoryMapper materialInventoryMapper;

    public MaterialInventoryQueryService(
        MaterialInventoryRepository materialInventoryRepository,
        MaterialInventoryMapper materialInventoryMapper
    ) {
        this.materialInventoryRepository = materialInventoryRepository;
        this.materialInventoryMapper = materialInventoryMapper;
    }

    /**
     * Return a {@link Page} of {@link MaterialInventoryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MaterialInventoryDTO> findByCriteria(MaterialInventoryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MaterialInventory> specification = createSpecification(criteria);
        return materialInventoryRepository.findAll(specification, page).map(materialInventoryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MaterialInventoryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MaterialInventory> specification = createSpecification(criteria);
        return materialInventoryRepository.count(specification);
    }

    /**
     * Function to convert {@link MaterialInventoryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MaterialInventory> createSpecification(MaterialInventoryCriteria criteria) {
        Specification<MaterialInventory> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(MaterialInventory_.owner, JoinType.LEFT);
                root.fetch(MaterialInventory_.abcIndicator, JoinType.LEFT);
                root.fetch(MaterialInventory_.unitOfMeasure, JoinType.LEFT);
                root.fetch(MaterialInventory_.materialType, JoinType.LEFT);
                root.fetch(MaterialInventory_.materialDiscipline, JoinType.LEFT);
                root.fetch(MaterialInventory_.materialCategory, JoinType.LEFT);
                root.fetch(MaterialInventory_.instockType, JoinType.LEFT);
                root.fetch(MaterialInventory_.unspscCode, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MaterialInventory_.id),
                    buildRangeSpecification(criteria.getTotalInstocked(), MaterialInventory_.totalInstocked),
                    buildRangeSpecification(criteria.getCurrentStock(), MaterialInventory_.currentStock),
                    buildRangeSpecification(criteria.getAvailableStock(), MaterialInventory_.availableStock),
                    buildRangeSpecification(criteria.getMinStock(), MaterialInventory_.minStock),
                    buildRangeSpecification(criteria.getMaxStock(), MaterialInventory_.maxStock),
                    buildRangeSpecification(criteria.getReorderStock(), MaterialInventory_.reorderStock),
                    buildRangeSpecification(criteria.getShelfLifeDay(), MaterialInventory_.shelfLifeDay),
                    buildSpecification(criteria.getUseLife(), MaterialInventory_.useLife),
                    buildStringSpecification(criteria.getCode(), MaterialInventory_.code),
                    buildStringSpecification(criteria.getName(), MaterialInventory_.name),
                    buildSpecification(criteria.getCriticalPart(), MaterialInventory_.criticalPart),
                    buildStringSpecification(criteria.getShortDescription(), MaterialInventory_.shortDescription),
                    buildStringSpecification(criteria.getLongDescription(), MaterialInventory_.longDescription),
                    buildSpecification(criteria.getHazardousMaterial(), MaterialInventory_.hazardousMaterial),
                    buildStringSpecification(criteria.getInstockRequirement(), MaterialInventory_.instockRequirement),
                    buildRangeSpecification(criteria.getTotalOutstocked(), MaterialInventory_.totalOutstocked),
                    buildRangeSpecification(criteria.getAvgUnitPrice(), MaterialInventory_.avgUnitPrice),
                    buildRangeSpecification(criteria.getSafetyStock(), MaterialInventory_.safetyStock),
                    buildRangeSpecification(criteria.getOnOrderQuantity(), MaterialInventory_.onOrderQuantity),
                    buildRangeSpecification(criteria.getToOrderQuantity(), MaterialInventory_.toOrderQuantity),
                    buildSpecification(criteria.getOwnerId(), root ->
                        root.join(MaterialInventory_.owner, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getAbcIndicatorId(), root ->
                        root.join(MaterialInventory_.abcIndicator, JoinType.LEFT).get(AbcIndicator_.id)
                    ),
                    buildSpecification(criteria.getUnitOfMeasureId(), root ->
                        root.join(MaterialInventory_.unitOfMeasure, JoinType.LEFT).get(UnitOfMeasure_.id)
                    ),
                    buildSpecification(criteria.getMaterialTypeId(), root ->
                        root.join(MaterialInventory_.materialType, JoinType.LEFT).get(MaterialType_.id)
                    ),
                    buildSpecification(criteria.getMaterialDisciplineId(), root ->
                        root.join(MaterialInventory_.materialDiscipline, JoinType.LEFT).get(MaterialDiscipline_.id)
                    ),
                    buildSpecification(criteria.getMaterialCategoryId(), root ->
                        root.join(MaterialInventory_.materialCategory, JoinType.LEFT).get(MaterialCategory_.id)
                    ),
                    buildSpecification(criteria.getInstockTypeId(), root ->
                        root.join(MaterialInventory_.instockType, JoinType.LEFT).get(InstockType_.id)
                    ),
                    buildSpecification(criteria.getUnspscCodeId(), root ->
                        root.join(MaterialInventory_.unspscCode, JoinType.LEFT).get(UnspscCode_.id)
                    )
                )
            );
        }
        return specification;
    }
}
