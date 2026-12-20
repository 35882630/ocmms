package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.AssetStatus;
import com.ocmms.cmms.repository.AssetStatusRepository;
import com.ocmms.cmms.service.criteria.AssetStatusCriteria;
import com.ocmms.cmms.service.dto.AssetStatusDTO;
import com.ocmms.cmms.service.mapper.AssetStatusMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link AssetStatus} entities in the database.
 * The main input is a {@link AssetStatusCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AssetStatusDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AssetStatusQueryService extends QueryService<AssetStatus> {

    private static final Logger LOG = LoggerFactory.getLogger(AssetStatusQueryService.class);

    private final AssetStatusRepository assetStatusRepository;

    private final AssetStatusMapper assetStatusMapper;

    public AssetStatusQueryService(AssetStatusRepository assetStatusRepository, AssetStatusMapper assetStatusMapper) {
        this.assetStatusRepository = assetStatusRepository;
        this.assetStatusMapper = assetStatusMapper;
    }

    /**
     * Return a {@link Page} of {@link AssetStatusDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AssetStatusDTO> findByCriteria(AssetStatusCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AssetStatus> specification = createSpecification(criteria);
        return assetStatusRepository.findAll(specification, page).map(assetStatusMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AssetStatusCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<AssetStatus> specification = createSpecification(criteria);
        return assetStatusRepository.count(specification);
    }

    /**
     * Function to convert {@link AssetStatusCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AssetStatus> createSpecification(AssetStatusCriteria criteria) {
        Specification<AssetStatus> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), AssetStatus_.id),
                    buildStringSpecification(criteria.getCode(), AssetStatus_.code),
                    buildStringSpecification(criteria.getDescription(), AssetStatus_.description),
                    buildStringSpecification(criteria.getCreatedBy(), AssetStatus_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), AssetStatus_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), AssetStatus_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), AssetStatus_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
