package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.EquipmentStatus;
import com.ocmms.cmms.repository.EquipmentStatusRepository;
import com.ocmms.cmms.service.criteria.EquipmentStatusCriteria;
import com.ocmms.cmms.service.dto.EquipmentStatusDTO;
import com.ocmms.cmms.service.mapper.EquipmentStatusMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link EquipmentStatus} entities in the database.
 * The main input is a {@link EquipmentStatusCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link EquipmentStatusDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class EquipmentStatusQueryService extends QueryService<EquipmentStatus> {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentStatusQueryService.class);

    private final EquipmentStatusRepository equipmentStatusRepository;

    private final EquipmentStatusMapper equipmentStatusMapper;

    public EquipmentStatusQueryService(EquipmentStatusRepository equipmentStatusRepository, EquipmentStatusMapper equipmentStatusMapper) {
        this.equipmentStatusRepository = equipmentStatusRepository;
        this.equipmentStatusMapper = equipmentStatusMapper;
    }

    /**
     * Return a {@link Page} of {@link EquipmentStatusDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<EquipmentStatusDTO> findByCriteria(EquipmentStatusCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<EquipmentStatus> specification = createSpecification(criteria);
        return equipmentStatusRepository.findAll(specification, page).map(equipmentStatusMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(EquipmentStatusCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<EquipmentStatus> specification = createSpecification(criteria);
        return equipmentStatusRepository.count(specification);
    }

    /**
     * Function to convert {@link EquipmentStatusCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<EquipmentStatus> createSpecification(EquipmentStatusCriteria criteria) {
        Specification<EquipmentStatus> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), EquipmentStatus_.id),
                    buildStringSpecification(criteria.getCode(), EquipmentStatus_.code),
                    buildStringSpecification(criteria.getDescription(), EquipmentStatus_.description),
                    buildStringSpecification(criteria.getMemo(), EquipmentStatus_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), EquipmentStatus_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), EquipmentStatus_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), EquipmentStatus_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), EquipmentStatus_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
