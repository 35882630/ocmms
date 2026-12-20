package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MaterialCategory;
import com.ocmms.cmms.repository.MaterialCategoryRepository;
import com.ocmms.cmms.service.criteria.MaterialCategoryCriteria;
import com.ocmms.cmms.service.dto.MaterialCategoryDTO;
import com.ocmms.cmms.service.mapper.MaterialCategoryMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link MaterialCategory} entities in the database.
 * The main input is a {@link MaterialCategoryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MaterialCategoryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MaterialCategoryQueryService extends QueryService<MaterialCategory> {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialCategoryQueryService.class);

    private final MaterialCategoryRepository materialCategoryRepository;

    private final MaterialCategoryMapper materialCategoryMapper;

    public MaterialCategoryQueryService(
        MaterialCategoryRepository materialCategoryRepository,
        MaterialCategoryMapper materialCategoryMapper
    ) {
        this.materialCategoryRepository = materialCategoryRepository;
        this.materialCategoryMapper = materialCategoryMapper;
    }

    /**
     * Return a {@link Page} of {@link MaterialCategoryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MaterialCategoryDTO> findByCriteria(MaterialCategoryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MaterialCategory> specification = createSpecification(criteria);
        return materialCategoryRepository.findAll(specification, page).map(materialCategoryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MaterialCategoryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MaterialCategory> specification = createSpecification(criteria);
        return materialCategoryRepository.count(specification);
    }

    /**
     * Function to convert {@link MaterialCategoryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MaterialCategory> createSpecification(MaterialCategoryCriteria criteria) {
        Specification<MaterialCategory> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MaterialCategory_.id),
                    buildStringSpecification(criteria.getCode(), MaterialCategory_.code),
                    buildStringSpecification(criteria.getDescription(), MaterialCategory_.description),
                    buildStringSpecification(criteria.getMemo(), MaterialCategory_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), MaterialCategory_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), MaterialCategory_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), MaterialCategory_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), MaterialCategory_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
