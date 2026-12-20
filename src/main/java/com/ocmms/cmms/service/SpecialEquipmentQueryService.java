package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.SpecialEquipment;
import com.ocmms.cmms.repository.SpecialEquipmentRepository;
import com.ocmms.cmms.service.criteria.SpecialEquipmentCriteria;
import com.ocmms.cmms.service.dto.SpecialEquipmentDTO;
import com.ocmms.cmms.service.mapper.SpecialEquipmentMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link SpecialEquipment} entities in the database.
 * The main input is a {@link SpecialEquipmentCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link SpecialEquipmentDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SpecialEquipmentQueryService extends QueryService<SpecialEquipment> {

    private static final Logger LOG = LoggerFactory.getLogger(SpecialEquipmentQueryService.class);

    private final SpecialEquipmentRepository specialEquipmentRepository;

    private final SpecialEquipmentMapper specialEquipmentMapper;

    public SpecialEquipmentQueryService(
        SpecialEquipmentRepository specialEquipmentRepository,
        SpecialEquipmentMapper specialEquipmentMapper
    ) {
        this.specialEquipmentRepository = specialEquipmentRepository;
        this.specialEquipmentMapper = specialEquipmentMapper;
    }

    /**
     * Return a {@link Page} of {@link SpecialEquipmentDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SpecialEquipmentDTO> findByCriteria(SpecialEquipmentCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<SpecialEquipment> specification = createSpecification(criteria);
        return specialEquipmentRepository.findAll(specification, page).map(specialEquipmentMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SpecialEquipmentCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<SpecialEquipment> specification = createSpecification(criteria);
        return specialEquipmentRepository.count(specification);
    }

    /**
     * Function to convert {@link SpecialEquipmentCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<SpecialEquipment> createSpecification(SpecialEquipmentCriteria criteria) {
        Specification<SpecialEquipment> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), SpecialEquipment_.id),
                    buildRangeSpecification(criteria.getBuildDate(), SpecialEquipment_.buildDate),
                    buildStringSpecification(criteria.getBuildUnitName(), SpecialEquipment_.buildUnitName),
                    buildStringSpecification(criteria.getBuildUnitUnitCode(), SpecialEquipment_.buildUnitUnitCode),
                    buildStringSpecification(criteria.getUnitName(), SpecialEquipment_.unitName),
                    buildRangeSpecification(criteria.getDesUseDate(), SpecialEquipment_.desUseDate),
                    buildStringSpecification(criteria.getCreatedBy(), SpecialEquipment_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), SpecialEquipment_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), SpecialEquipment_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), SpecialEquipment_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
