package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.UnitOfMeasureRepository;
import com.ocmms.cmms.service.criteria.UnitOfMeasureCriteria;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import com.ocmms.cmms.service.mapper.UnitOfMeasureMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link UnitOfMeasure} entities in the database.
 * The main input is a {@link UnitOfMeasureCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link UnitOfMeasureDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class UnitOfMeasureQueryService extends QueryService<UnitOfMeasure> {

    private static final Logger LOG = LoggerFactory.getLogger(UnitOfMeasureQueryService.class);

    private final UnitOfMeasureRepository unitOfMeasureRepository;

    private final UnitOfMeasureMapper unitOfMeasureMapper;

    public UnitOfMeasureQueryService(UnitOfMeasureRepository unitOfMeasureRepository, UnitOfMeasureMapper unitOfMeasureMapper) {
        this.unitOfMeasureRepository = unitOfMeasureRepository;
        this.unitOfMeasureMapper = unitOfMeasureMapper;
    }

    /**
     * Return a {@link Page} of {@link UnitOfMeasureDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<UnitOfMeasureDTO> findByCriteria(UnitOfMeasureCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<UnitOfMeasure> specification = createSpecification(criteria);
        return unitOfMeasureRepository.findAll(specification, page).map(unitOfMeasureMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(UnitOfMeasureCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<UnitOfMeasure> specification = createSpecification(criteria);
        return unitOfMeasureRepository.count(specification);
    }

    /**
     * Function to convert {@link UnitOfMeasureCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<UnitOfMeasure> createSpecification(UnitOfMeasureCriteria criteria) {
        Specification<UnitOfMeasure> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), UnitOfMeasure_.id),
                    buildStringSpecification(criteria.getSymbol(), UnitOfMeasure_.symbol),
                    buildStringSpecification(criteria.getUnit(), UnitOfMeasure_.unit),
                    buildStringSpecification(criteria.getSystem(), UnitOfMeasure_.system),
                    buildStringSpecification(criteria.getType(), UnitOfMeasure_.type),
                    buildStringSpecification(criteria.getDescription(), UnitOfMeasure_.description),
                    buildStringSpecification(criteria.getMeasurement(), UnitOfMeasure_.measurement),
                    buildStringSpecification(criteria.getCreatedBy(), UnitOfMeasure_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), UnitOfMeasure_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), UnitOfMeasure_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), UnitOfMeasure_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
