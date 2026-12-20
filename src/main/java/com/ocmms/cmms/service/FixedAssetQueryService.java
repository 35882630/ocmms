package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.repository.FixedAssetRepository;
import com.ocmms.cmms.service.criteria.FixedAssetCriteria;
import com.ocmms.cmms.service.dto.FixedAssetDTO;
import com.ocmms.cmms.service.mapper.FixedAssetMapper;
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
 * Service for executing complex queries for {@link FixedAsset} entities in the database.
 * The main input is a {@link FixedAssetCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link FixedAssetDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class FixedAssetQueryService extends QueryService<FixedAsset> {

    private static final Logger LOG = LoggerFactory.getLogger(FixedAssetQueryService.class);

    private final FixedAssetRepository fixedAssetRepository;

    private final FixedAssetMapper fixedAssetMapper;

    public FixedAssetQueryService(FixedAssetRepository fixedAssetRepository, FixedAssetMapper fixedAssetMapper) {
        this.fixedAssetRepository = fixedAssetRepository;
        this.fixedAssetMapper = fixedAssetMapper;
    }

    /**
     * Return a {@link Page} of {@link FixedAssetDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<FixedAssetDTO> findByCriteria(FixedAssetCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<FixedAsset> specification = createSpecification(criteria);
        return fixedAssetRepository.findAll(specification, page).map(fixedAssetMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(FixedAssetCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<FixedAsset> specification = createSpecification(criteria);
        return fixedAssetRepository.count(specification);
    }

    /**
     * Function to convert {@link FixedAssetCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<FixedAsset> createSpecification(FixedAssetCriteria criteria) {
        Specification<FixedAsset> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(FixedAsset_.assetStatus, JoinType.LEFT);
                root.fetch(FixedAsset_.assetType, JoinType.LEFT);
                root.fetch(FixedAsset_.organization, JoinType.LEFT);
                root.fetch(FixedAsset_.focalPoint, JoinType.LEFT);
                root.fetch(FixedAsset_.capitalizedCurrency, JoinType.LEFT);
                root.fetch(FixedAsset_.costCenter, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), FixedAsset_.id),
                    buildStringSpecification(criteria.getAssetCode(), FixedAsset_.assetCode),
                    buildStringSpecification(criteria.getDescription(), FixedAsset_.description),
                    buildStringSpecification(criteria.getLocalDescription(), FixedAsset_.localDescription),
                    buildRangeSpecification(criteria.getAcquiredDate(), FixedAsset_.acquiredDate),
                    buildRangeSpecification(criteria.getCapitalizedDate(), FixedAsset_.capitalizedDate),
                    buildRangeSpecification(criteria.getCapitalizedValue(), FixedAsset_.capitalizedValue),
                    buildRangeSpecification(criteria.getDepreciationYear(), FixedAsset_.depreciationYear),
                    buildStringSpecification(criteria.getProjectNumber(), FixedAsset_.projectNumber),
                    buildStringSpecification(criteria.getContract(), FixedAsset_.contract),
                    buildStringSpecification(criteria.getDepartment(), FixedAsset_.department),
                    buildStringSpecification(criteria.getLocation(), FixedAsset_.location),
                    buildStringSpecification(criteria.getRoom(), FixedAsset_.room),
                    buildStringSpecification(criteria.getMemo(), FixedAsset_.memo),
                    buildRangeSpecification(criteria.getDisposedDate(), FixedAsset_.disposedDate),
                    buildStringSpecification(criteria.getCreatedBy(), FixedAsset_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), FixedAsset_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), FixedAsset_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), FixedAsset_.lastModifiedDate),
                    buildSpecification(criteria.getAssetStatusId(), root ->
                        root.join(FixedAsset_.assetStatus, JoinType.LEFT).get(AssetStatus_.id)
                    ),
                    buildSpecification(criteria.getAssetTypeId(), root ->
                        root.join(FixedAsset_.assetType, JoinType.LEFT).get(AssetType_.id)
                    ),
                    buildSpecification(criteria.getOrganizationId(), root ->
                        root.join(FixedAsset_.organization, JoinType.LEFT).get(Organization_.id)
                    ),
                    buildSpecification(criteria.getFocalPointId(), root ->
                        root.join(FixedAsset_.focalPoint, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getCapitalizedCurrencyId(), root ->
                        root.join(FixedAsset_.capitalizedCurrency, JoinType.LEFT).get(Currency_.id)
                    ),
                    buildSpecification(criteria.getCostCenterId(), root ->
                        root.join(FixedAsset_.costCenter, JoinType.LEFT).get(CostCenter_.id)
                    )
                )
            );
        }
        return specification;
    }
}
