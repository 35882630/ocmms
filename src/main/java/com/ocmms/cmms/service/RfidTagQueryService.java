package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.RfidTag;
import com.ocmms.cmms.repository.RfidTagRepository;
import com.ocmms.cmms.service.criteria.RfidTagCriteria;
import com.ocmms.cmms.service.dto.RfidTagDTO;
import com.ocmms.cmms.service.mapper.RfidTagMapper;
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
 * Service for executing complex queries for {@link RfidTag} entities in the database.
 * The main input is a {@link RfidTagCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link RfidTagDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RfidTagQueryService extends QueryService<RfidTag> {

    private static final Logger LOG = LoggerFactory.getLogger(RfidTagQueryService.class);

    private final RfidTagRepository rfidTagRepository;

    private final RfidTagMapper rfidTagMapper;

    public RfidTagQueryService(RfidTagRepository rfidTagRepository, RfidTagMapper rfidTagMapper) {
        this.rfidTagRepository = rfidTagRepository;
        this.rfidTagMapper = rfidTagMapper;
    }

    /**
     * Return a {@link Page} of {@link RfidTagDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RfidTagDTO> findByCriteria(RfidTagCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RfidTag> specification = createSpecification(criteria);
        return rfidTagRepository.findAll(specification, page).map(rfidTagMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RfidTagCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<RfidTag> specification = createSpecification(criteria);
        return rfidTagRepository.count(specification);
    }

    /**
     * Function to convert {@link RfidTagCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RfidTag> createSpecification(RfidTagCriteria criteria) {
        Specification<RfidTag> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(RfidTag_.equipment, JoinType.LEFT);
                root.fetch(RfidTag_.materialInventory, JoinType.LEFT);
                root.fetch(RfidTag_.fixedAsset, JoinType.LEFT);
                root.fetch(RfidTag_.lastKnownFunctionalLocation, JoinType.LEFT);
                root.fetch(RfidTag_.lastKnownWarehouse, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), RfidTag_.id),
                    buildStringSpecification(criteria.getTagUid(), RfidTag_.tagUid),
                    buildStringSpecification(criteria.getTid(), RfidTag_.tid),
                    buildSpecification(criteria.getTagType(), RfidTag_.tagType),
                    buildSpecification(criteria.getGoodsType(), RfidTag_.goodsType),
                    buildStringSpecification(criteria.getGoodsCode(), RfidTag_.goodsCode),
                    buildStringSpecification(criteria.getGoodsName(), RfidTag_.goodsName),
                    buildSpecification(criteria.getTagStatus(), RfidTag_.tagStatus),
                    buildSpecification(criteria.getTrackingStatus(), RfidTag_.trackingStatus),
                    buildRangeSpecification(criteria.getRegisteredAt(), RfidTag_.registeredAt),
                    buildRangeSpecification(criteria.getLastSeenAt(), RfidTag_.lastSeenAt),
                    buildRangeSpecification(criteria.getLastSignalStrength(), RfidTag_.lastSignalStrength),
                    buildSpecification(criteria.getLastEventType(), RfidTag_.lastEventType),
                    buildStringSpecification(criteria.getCreatedBy(), RfidTag_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), RfidTag_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), RfidTag_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), RfidTag_.lastModifiedDate),
                    buildSpecification(criteria.getEquipmentId(), root -> root.join(RfidTag_.equipment, JoinType.LEFT).get(Equipment_.id)),
                    buildSpecification(criteria.getMaterialInventoryId(), root ->
                        root.join(RfidTag_.materialInventory, JoinType.LEFT).get(MaterialInventory_.id)
                    ),
                    buildSpecification(criteria.getFixedAssetId(), root ->
                        root.join(RfidTag_.fixedAsset, JoinType.LEFT).get(FixedAsset_.id)
                    ),
                    buildSpecification(criteria.getLastKnownFunctionalLocationId(), root ->
                        root.join(RfidTag_.lastKnownFunctionalLocation, JoinType.LEFT).get(FunctionalLocation_.id)
                    ),
                    buildSpecification(criteria.getLastKnownWarehouseId(), root ->
                        root.join(RfidTag_.lastKnownWarehouse, JoinType.LEFT).get(Warehouse_.id)
                    )
                )
            );
        }
        return specification;
    }
}
