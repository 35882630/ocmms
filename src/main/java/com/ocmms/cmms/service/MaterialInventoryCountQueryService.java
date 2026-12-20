package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MaterialInventoryCount;
import com.ocmms.cmms.repository.MaterialInventoryCountRepository;
import com.ocmms.cmms.service.criteria.MaterialInventoryCountCriteria;
import com.ocmms.cmms.service.dto.MaterialInventoryCountDTO;
import com.ocmms.cmms.service.mapper.MaterialInventoryCountMapper;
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
 * Service for executing complex queries for {@link MaterialInventoryCount} entities in the database.
 * The main input is a {@link MaterialInventoryCountCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MaterialInventoryCountDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MaterialInventoryCountQueryService extends QueryService<MaterialInventoryCount> {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInventoryCountQueryService.class);

    private final MaterialInventoryCountRepository materialInventoryCountRepository;

    private final MaterialInventoryCountMapper materialInventoryCountMapper;

    public MaterialInventoryCountQueryService(
        MaterialInventoryCountRepository materialInventoryCountRepository,
        MaterialInventoryCountMapper materialInventoryCountMapper
    ) {
        this.materialInventoryCountRepository = materialInventoryCountRepository;
        this.materialInventoryCountMapper = materialInventoryCountMapper;
    }

    /**
     * Return a {@link Page} of {@link MaterialInventoryCountDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MaterialInventoryCountDTO> findByCriteria(MaterialInventoryCountCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MaterialInventoryCount> specification = createSpecification(criteria);
        return materialInventoryCountRepository.findAll(specification, page).map(materialInventoryCountMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MaterialInventoryCountCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MaterialInventoryCount> specification = createSpecification(criteria);
        return materialInventoryCountRepository.count(specification);
    }

    /**
     * Function to convert {@link MaterialInventoryCountCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MaterialInventoryCount> createSpecification(MaterialInventoryCountCriteria criteria) {
        Specification<MaterialInventoryCount> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(MaterialInventoryCount_.coordinator, JoinType.LEFT);
                root.fetch(MaterialInventoryCount_.approvedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MaterialInventoryCount_.id),
                    buildStringSpecification(criteria.getInventoryCode(), MaterialInventoryCount_.inventoryCode),
                    buildStringSpecification(criteria.getName(), MaterialInventoryCount_.name),
                    buildSpecification(criteria.getInventoryType(), MaterialInventoryCount_.inventoryType),
                    buildSpecification(criteria.getStatus(), MaterialInventoryCount_.status),
                    buildStringSpecification(criteria.getScopeDescription(), MaterialInventoryCount_.scopeDescription),
                    buildRangeSpecification(criteria.getInventoryDate(), MaterialInventoryCount_.inventoryDate),
                    buildRangeSpecification(criteria.getPlannedStart(), MaterialInventoryCount_.plannedStart),
                    buildRangeSpecification(criteria.getPlannedFinish(), MaterialInventoryCount_.plannedFinish),
                    buildRangeSpecification(criteria.getStartedAt(), MaterialInventoryCount_.startedAt),
                    buildRangeSpecification(criteria.getSubmittedAt(), MaterialInventoryCount_.submittedAt),
                    buildRangeSpecification(criteria.getApprovedAt(), MaterialInventoryCount_.approvedAt),
                    buildRangeSpecification(criteria.getClosedAt(), MaterialInventoryCount_.closedAt),
                    buildStringSpecification(criteria.getMemo(), MaterialInventoryCount_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), MaterialInventoryCount_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), MaterialInventoryCount_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), MaterialInventoryCount_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), MaterialInventoryCount_.lastModifiedDate),
                    buildSpecification(criteria.getCoordinatorId(), root ->
                        root.join(MaterialInventoryCount_.coordinator, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getApprovedById(), root ->
                        root.join(MaterialInventoryCount_.approvedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
