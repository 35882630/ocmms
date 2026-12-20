package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.EquipmentCategory;
import com.ocmms.cmms.repository.EquipmentCategoryRepository;
import com.ocmms.cmms.service.criteria.EquipmentCategoryCriteria;
import com.ocmms.cmms.service.dto.EquipmentCategoryDTO;
import com.ocmms.cmms.service.mapper.EquipmentCategoryMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link EquipmentCategory} entities in the database.
 * The main input is a {@link EquipmentCategoryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link EquipmentCategoryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class EquipmentCategoryQueryService extends QueryService<EquipmentCategory> {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentCategoryQueryService.class);

    private final EquipmentCategoryRepository equipmentCategoryRepository;

    private final EquipmentCategoryMapper equipmentCategoryMapper;

    public EquipmentCategoryQueryService(
        EquipmentCategoryRepository equipmentCategoryRepository,
        EquipmentCategoryMapper equipmentCategoryMapper
    ) {
        this.equipmentCategoryRepository = equipmentCategoryRepository;
        this.equipmentCategoryMapper = equipmentCategoryMapper;
    }

    /**
     * Return a {@link Page} of {@link EquipmentCategoryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<EquipmentCategoryDTO> findByCriteria(EquipmentCategoryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<EquipmentCategory> specification = createSpecification(criteria);
        return equipmentCategoryRepository.findAll(specification, page).map(equipmentCategoryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(EquipmentCategoryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<EquipmentCategory> specification = createSpecification(criteria);
        return equipmentCategoryRepository.count(specification);
    }

    /**
     * Function to convert {@link EquipmentCategoryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<EquipmentCategory> createSpecification(EquipmentCategoryCriteria criteria) {
        Specification<EquipmentCategory> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), EquipmentCategory_.id),
                    buildStringSpecification(criteria.getDescription(), EquipmentCategory_.description),
                    buildStringSpecification(criteria.getCode(), EquipmentCategory_.code),
                    buildStringSpecification(criteria.getCreatedBy(), EquipmentCategory_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), EquipmentCategory_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), EquipmentCategory_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), EquipmentCategory_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
