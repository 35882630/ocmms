package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.EquipmentType;
import com.ocmms.cmms.repository.EquipmentTypeRepository;
import com.ocmms.cmms.service.criteria.EquipmentTypeCriteria;
import com.ocmms.cmms.service.dto.EquipmentTypeDTO;
import com.ocmms.cmms.service.mapper.EquipmentTypeMapper;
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
 * Service for executing complex queries for {@link EquipmentType} entities in the database.
 * The main input is a {@link EquipmentTypeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link EquipmentTypeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class EquipmentTypeQueryService extends QueryService<EquipmentType> {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentTypeQueryService.class);

    private final EquipmentTypeRepository equipmentTypeRepository;

    private final EquipmentTypeMapper equipmentTypeMapper;

    public EquipmentTypeQueryService(EquipmentTypeRepository equipmentTypeRepository, EquipmentTypeMapper equipmentTypeMapper) {
        this.equipmentTypeRepository = equipmentTypeRepository;
        this.equipmentTypeMapper = equipmentTypeMapper;
    }

    /**
     * Return a {@link Page} of {@link EquipmentTypeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<EquipmentTypeDTO> findByCriteria(EquipmentTypeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<EquipmentType> specification = createSpecification(criteria);
        return equipmentTypeRepository.findAll(specification, page).map(equipmentTypeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(EquipmentTypeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<EquipmentType> specification = createSpecification(criteria);
        return equipmentTypeRepository.count(specification);
    }

    /**
     * Function to convert {@link EquipmentTypeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<EquipmentType> createSpecification(EquipmentTypeCriteria criteria) {
        Specification<EquipmentType> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(EquipmentType_.parentEquipmentType, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), EquipmentType_.id),
                    buildStringSpecification(criteria.getCode(), EquipmentType_.code),
                    buildStringSpecification(criteria.getDescription(), EquipmentType_.description),
                    buildSpecification(criteria.getRoot(), EquipmentType_.root),
                    buildStringSpecification(criteria.getMemo(), EquipmentType_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), EquipmentType_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), EquipmentType_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), EquipmentType_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), EquipmentType_.lastModifiedDate),
                    buildSpecification(criteria.getParentEquipmentTypeId(), root ->
                        root.join(EquipmentType_.parentEquipmentType, JoinType.LEFT).get(EquipmentType_.id)
                    )
                )
            );
        }
        return specification;
    }
}
