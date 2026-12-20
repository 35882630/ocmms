package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.RegulatoryType;
import com.ocmms.cmms.repository.RegulatoryTypeRepository;
import com.ocmms.cmms.service.criteria.RegulatoryTypeCriteria;
import com.ocmms.cmms.service.dto.RegulatoryTypeDTO;
import com.ocmms.cmms.service.mapper.RegulatoryTypeMapper;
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
 * Service for executing complex queries for {@link RegulatoryType} entities in the database.
 * The main input is a {@link RegulatoryTypeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link RegulatoryTypeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RegulatoryTypeQueryService extends QueryService<RegulatoryType> {

    private static final Logger LOG = LoggerFactory.getLogger(RegulatoryTypeQueryService.class);

    private final RegulatoryTypeRepository regulatoryTypeRepository;

    private final RegulatoryTypeMapper regulatoryTypeMapper;

    public RegulatoryTypeQueryService(RegulatoryTypeRepository regulatoryTypeRepository, RegulatoryTypeMapper regulatoryTypeMapper) {
        this.regulatoryTypeRepository = regulatoryTypeRepository;
        this.regulatoryTypeMapper = regulatoryTypeMapper;
    }

    /**
     * Return a {@link Page} of {@link RegulatoryTypeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RegulatoryTypeDTO> findByCriteria(RegulatoryTypeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RegulatoryType> specification = createSpecification(criteria);
        return regulatoryTypeRepository.findAll(specification, page).map(regulatoryTypeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RegulatoryTypeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<RegulatoryType> specification = createSpecification(criteria);
        return regulatoryTypeRepository.count(specification);
    }

    /**
     * Function to convert {@link RegulatoryTypeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RegulatoryType> createSpecification(RegulatoryTypeCriteria criteria) {
        Specification<RegulatoryType> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(RegulatoryType_.parentType, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), RegulatoryType_.id),
                    buildStringSpecification(criteria.getCode(), RegulatoryType_.code),
                    buildStringSpecification(criteria.getDescription(), RegulatoryType_.description),
                    buildSpecification(criteria.getRoot(), RegulatoryType_.root),
                    buildStringSpecification(criteria.getMemo(), RegulatoryType_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), RegulatoryType_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), RegulatoryType_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), RegulatoryType_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), RegulatoryType_.lastModifiedDate),
                    buildSpecification(criteria.getParentTypeId(), root ->
                        root.join(RegulatoryType_.parentType, JoinType.LEFT).get(RegulatoryType_.id)
                    )
                )
            );
        }
        return specification;
    }
}
