package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.EhssCriticalType;
import com.ocmms.cmms.repository.EhssCriticalTypeRepository;
import com.ocmms.cmms.service.criteria.EhssCriticalTypeCriteria;
import com.ocmms.cmms.service.dto.EhssCriticalTypeDTO;
import com.ocmms.cmms.service.mapper.EhssCriticalTypeMapper;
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
 * Service for executing complex queries for {@link EhssCriticalType} entities in the database.
 * The main input is a {@link EhssCriticalTypeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link EhssCriticalTypeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class EhssCriticalTypeQueryService extends QueryService<EhssCriticalType> {

    private static final Logger LOG = LoggerFactory.getLogger(EhssCriticalTypeQueryService.class);

    private final EhssCriticalTypeRepository ehssCriticalTypeRepository;

    private final EhssCriticalTypeMapper ehssCriticalTypeMapper;

    public EhssCriticalTypeQueryService(
        EhssCriticalTypeRepository ehssCriticalTypeRepository,
        EhssCriticalTypeMapper ehssCriticalTypeMapper
    ) {
        this.ehssCriticalTypeRepository = ehssCriticalTypeRepository;
        this.ehssCriticalTypeMapper = ehssCriticalTypeMapper;
    }

    /**
     * Return a {@link Page} of {@link EhssCriticalTypeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<EhssCriticalTypeDTO> findByCriteria(EhssCriticalTypeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<EhssCriticalType> specification = createSpecification(criteria);
        return ehssCriticalTypeRepository.findAll(specification, page).map(ehssCriticalTypeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(EhssCriticalTypeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<EhssCriticalType> specification = createSpecification(criteria);
        return ehssCriticalTypeRepository.count(specification);
    }

    /**
     * Function to convert {@link EhssCriticalTypeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<EhssCriticalType> createSpecification(EhssCriticalTypeCriteria criteria) {
        Specification<EhssCriticalType> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(EhssCriticalType_.parentCriticalType, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), EhssCriticalType_.id),
                    buildStringSpecification(criteria.getCode(), EhssCriticalType_.code),
                    buildSpecification(criteria.getRoot(), EhssCriticalType_.root),
                    buildStringSpecification(criteria.getDescription(), EhssCriticalType_.description),
                    buildStringSpecification(criteria.getRiskMatrix(), EhssCriticalType_.riskMatrix),
                    buildStringSpecification(criteria.getMemo(), EhssCriticalType_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), EhssCriticalType_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), EhssCriticalType_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), EhssCriticalType_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), EhssCriticalType_.lastModifiedDate),
                    buildSpecification(criteria.getParentCriticalTypeId(), root ->
                        root.join(EhssCriticalType_.parentCriticalType, JoinType.LEFT).get(EhssCriticalType_.id)
                    )
                )
            );
        }
        return specification;
    }
}
