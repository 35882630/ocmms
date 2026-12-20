package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.AssetType;
import com.ocmms.cmms.repository.AssetTypeRepository;
import com.ocmms.cmms.service.criteria.AssetTypeCriteria;
import com.ocmms.cmms.service.dto.AssetTypeDTO;
import com.ocmms.cmms.service.mapper.AssetTypeMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link AssetType} entities in the database.
 * The main input is a {@link AssetTypeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AssetTypeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AssetTypeQueryService extends QueryService<AssetType> {

    private static final Logger LOG = LoggerFactory.getLogger(AssetTypeQueryService.class);

    private final AssetTypeRepository assetTypeRepository;

    private final AssetTypeMapper assetTypeMapper;

    public AssetTypeQueryService(AssetTypeRepository assetTypeRepository, AssetTypeMapper assetTypeMapper) {
        this.assetTypeRepository = assetTypeRepository;
        this.assetTypeMapper = assetTypeMapper;
    }

    /**
     * Return a {@link Page} of {@link AssetTypeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AssetTypeDTO> findByCriteria(AssetTypeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AssetType> specification = createSpecification(criteria);
        return assetTypeRepository.findAll(specification, page).map(assetTypeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AssetTypeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<AssetType> specification = createSpecification(criteria);
        return assetTypeRepository.count(specification);
    }

    /**
     * Function to convert {@link AssetTypeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AssetType> createSpecification(AssetTypeCriteria criteria) {
        Specification<AssetType> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), AssetType_.id),
                    buildStringSpecification(criteria.getCode(), AssetType_.code),
                    buildStringSpecification(criteria.getDescription(), AssetType_.description),
                    buildStringSpecification(criteria.getCreatedBy(), AssetType_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), AssetType_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), AssetType_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), AssetType_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
