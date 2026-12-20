package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MaterialType;
import com.ocmms.cmms.repository.MaterialTypeRepository;
import com.ocmms.cmms.service.criteria.MaterialTypeCriteria;
import com.ocmms.cmms.service.dto.MaterialTypeDTO;
import com.ocmms.cmms.service.mapper.MaterialTypeMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link MaterialType} entities in the database.
 * The main input is a {@link MaterialTypeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MaterialTypeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MaterialTypeQueryService extends QueryService<MaterialType> {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialTypeQueryService.class);

    private final MaterialTypeRepository materialTypeRepository;

    private final MaterialTypeMapper materialTypeMapper;

    public MaterialTypeQueryService(MaterialTypeRepository materialTypeRepository, MaterialTypeMapper materialTypeMapper) {
        this.materialTypeRepository = materialTypeRepository;
        this.materialTypeMapper = materialTypeMapper;
    }

    /**
     * Return a {@link Page} of {@link MaterialTypeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MaterialTypeDTO> findByCriteria(MaterialTypeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MaterialType> specification = createSpecification(criteria);
        return materialTypeRepository.findAll(specification, page).map(materialTypeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MaterialTypeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MaterialType> specification = createSpecification(criteria);
        return materialTypeRepository.count(specification);
    }

    /**
     * Function to convert {@link MaterialTypeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MaterialType> createSpecification(MaterialTypeCriteria criteria) {
        Specification<MaterialType> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MaterialType_.id),
                    buildStringSpecification(criteria.getCode(), MaterialType_.code),
                    buildStringSpecification(criteria.getDescription(), MaterialType_.description),
                    buildStringSpecification(criteria.getCreatedBy(), MaterialType_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), MaterialType_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), MaterialType_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), MaterialType_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
