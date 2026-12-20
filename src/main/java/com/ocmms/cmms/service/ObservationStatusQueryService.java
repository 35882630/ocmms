package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ObservationStatus;
import com.ocmms.cmms.repository.ObservationStatusRepository;
import com.ocmms.cmms.service.criteria.ObservationStatusCriteria;
import com.ocmms.cmms.service.dto.ObservationStatusDTO;
import com.ocmms.cmms.service.mapper.ObservationStatusMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link ObservationStatus} entities in the database.
 * The main input is a {@link ObservationStatusCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ObservationStatusDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ObservationStatusQueryService extends QueryService<ObservationStatus> {

    private static final Logger LOG = LoggerFactory.getLogger(ObservationStatusQueryService.class);

    private final ObservationStatusRepository observationStatusRepository;

    private final ObservationStatusMapper observationStatusMapper;

    public ObservationStatusQueryService(
        ObservationStatusRepository observationStatusRepository,
        ObservationStatusMapper observationStatusMapper
    ) {
        this.observationStatusRepository = observationStatusRepository;
        this.observationStatusMapper = observationStatusMapper;
    }

    /**
     * Return a {@link Page} of {@link ObservationStatusDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ObservationStatusDTO> findByCriteria(ObservationStatusCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ObservationStatus> specification = createSpecification(criteria);
        return observationStatusRepository.findAll(specification, page).map(observationStatusMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ObservationStatusCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ObservationStatus> specification = createSpecification(criteria);
        return observationStatusRepository.count(specification);
    }

    /**
     * Function to convert {@link ObservationStatusCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ObservationStatus> createSpecification(ObservationStatusCriteria criteria) {
        Specification<ObservationStatus> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ObservationStatus_.id),
                    buildStringSpecification(criteria.getCode(), ObservationStatus_.code),
                    buildStringSpecification(criteria.getDescription(), ObservationStatus_.description),
                    buildStringSpecification(criteria.getCreatedBy(), ObservationStatus_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ObservationStatus_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ObservationStatus_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ObservationStatus_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
