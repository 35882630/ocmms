package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ObservationHazardous;
import com.ocmms.cmms.repository.ObservationHazardousRepository;
import com.ocmms.cmms.service.criteria.ObservationHazardousCriteria;
import com.ocmms.cmms.service.dto.ObservationHazardousDTO;
import com.ocmms.cmms.service.mapper.ObservationHazardousMapper;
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
 * Service for executing complex queries for {@link ObservationHazardous} entities in the database.
 * The main input is a {@link ObservationHazardousCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ObservationHazardousDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ObservationHazardousQueryService extends QueryService<ObservationHazardous> {

    private static final Logger LOG = LoggerFactory.getLogger(ObservationHazardousQueryService.class);

    private final ObservationHazardousRepository observationHazardousRepository;

    private final ObservationHazardousMapper observationHazardousMapper;

    public ObservationHazardousQueryService(
        ObservationHazardousRepository observationHazardousRepository,
        ObservationHazardousMapper observationHazardousMapper
    ) {
        this.observationHazardousRepository = observationHazardousRepository;
        this.observationHazardousMapper = observationHazardousMapper;
    }

    /**
     * Return a {@link Page} of {@link ObservationHazardousDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ObservationHazardousDTO> findByCriteria(ObservationHazardousCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ObservationHazardous> specification = createSpecification(criteria);
        return observationHazardousRepository.findAll(specification, page).map(observationHazardousMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ObservationHazardousCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ObservationHazardous> specification = createSpecification(criteria);
        return observationHazardousRepository.count(specification);
    }

    /**
     * Function to convert {@link ObservationHazardousCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ObservationHazardous> createSpecification(ObservationHazardousCriteria criteria) {
        Specification<ObservationHazardous> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ObservationHazardous_.submitter, JoinType.LEFT);
                root.fetch(ObservationHazardous_.owner, JoinType.LEFT);
                root.fetch(ObservationHazardous_.functionalLocation, JoinType.LEFT);
                root.fetch(ObservationHazardous_.equipment, JoinType.LEFT);
                root.fetch(ObservationHazardous_.abcIndicator, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ObservationHazardous_.id),
                    buildStringSpecification(criteria.getDescription(), ObservationHazardous_.description),
                    buildRangeSpecification(criteria.getSubmitDate(), ObservationHazardous_.submitDate),
                    buildRangeSpecification(criteria.getObservationDateTime(), ObservationHazardous_.observationDateTime),
                    buildSpecification(criteria.getHighPotential(), ObservationHazardous_.highPotential),
                    buildStringSpecification(criteria.getMemo(), ObservationHazardous_.memo),
                    buildRangeSpecification(criteria.getRewardPoint(), ObservationHazardous_.rewardPoint),
                    buildRangeSpecification(criteria.getPlannedCompletionTime(), ObservationHazardous_.plannedCompletionTime),
                    buildSpecification(criteria.getOverDue(), ObservationHazardous_.overDue),
                    buildRangeSpecification(criteria.getActualCompletionTime(), ObservationHazardous_.actualCompletionTime),
                    buildStringSpecification(criteria.getCode(), ObservationHazardous_.code),
                    buildSpecification(criteria.getSeverity(), ObservationHazardous_.severity),
                    buildSpecification(criteria.getCategory(), ObservationHazardous_.category),
                    buildSpecification(criteria.getType(), ObservationHazardous_.type),
                    buildSpecification(criteria.getStatus(), ObservationHazardous_.status),
                    buildStringSpecification(criteria.getCreatedBy(), ObservationHazardous_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ObservationHazardous_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ObservationHazardous_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ObservationHazardous_.lastModifiedDate),
                    buildSpecification(criteria.getSubmitterId(), root ->
                        root.join(ObservationHazardous_.submitter, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getOwnerId(), root ->
                        root.join(ObservationHazardous_.owner, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getFunctionalLocationId(), root ->
                        root.join(ObservationHazardous_.functionalLocation, JoinType.LEFT).get(FunctionalLocation_.id)
                    ),
                    buildSpecification(criteria.getEquipmentId(), root ->
                        root.join(ObservationHazardous_.equipment, JoinType.LEFT).get(Equipment_.id)
                    ),
                    buildSpecification(criteria.getAbcIndicatorId(), root ->
                        root.join(ObservationHazardous_.abcIndicator, JoinType.LEFT).get(AbcIndicator_.id)
                    )
                )
            );
        }
        return specification;
    }
}
