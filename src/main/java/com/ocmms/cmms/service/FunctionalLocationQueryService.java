package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.repository.FunctionalLocationRepository;
import com.ocmms.cmms.service.criteria.FunctionalLocationCriteria;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.mapper.FunctionalLocationMapper;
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
 * Service for executing complex queries for {@link FunctionalLocation} entities in the database.
 * The main input is a {@link FunctionalLocationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link FunctionalLocationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class FunctionalLocationQueryService extends QueryService<FunctionalLocation> {

    private static final Logger LOG = LoggerFactory.getLogger(FunctionalLocationQueryService.class);

    private final FunctionalLocationRepository functionalLocationRepository;

    private final FunctionalLocationMapper functionalLocationMapper;

    public FunctionalLocationQueryService(
        FunctionalLocationRepository functionalLocationRepository,
        FunctionalLocationMapper functionalLocationMapper
    ) {
        this.functionalLocationRepository = functionalLocationRepository;
        this.functionalLocationMapper = functionalLocationMapper;
    }

    /**
     * Return a {@link Page} of {@link FunctionalLocationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<FunctionalLocationDTO> findByCriteria(FunctionalLocationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<FunctionalLocation> specification = createSpecification(criteria);
        return functionalLocationRepository.findAll(specification, page).map(functionalLocationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(FunctionalLocationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<FunctionalLocation> specification = createSpecification(criteria);
        return functionalLocationRepository.count(specification);
    }

    /**
     * Function to convert {@link FunctionalLocationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<FunctionalLocation> createSpecification(FunctionalLocationCriteria criteria) {
        Specification<FunctionalLocation> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(FunctionalLocation_.abcIndicator, JoinType.LEFT);
                root.fetch(FunctionalLocation_.organization, JoinType.LEFT);
                root.fetch(FunctionalLocation_.plantSection, JoinType.LEFT);
                root.fetch(FunctionalLocation_.plantLocation, JoinType.LEFT);
                root.fetch(FunctionalLocation_.owner, JoinType.LEFT);
                root.fetch(FunctionalLocation_.parentLocation, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), FunctionalLocation_.id),
                    buildSpecification(criteria.getRoot(), FunctionalLocation_.root),
                    buildStringSpecification(criteria.getTag(), FunctionalLocation_.tag),
                    buildStringSpecification(criteria.getDescription(), FunctionalLocation_.description),
                    buildStringSpecification(criteria.getMemo(), FunctionalLocation_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), FunctionalLocation_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), FunctionalLocation_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), FunctionalLocation_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), FunctionalLocation_.lastModifiedDate),
                    buildSpecification(criteria.getAbcIndicatorId(), root ->
                        root.join(FunctionalLocation_.abcIndicator, JoinType.LEFT).get(AbcIndicator_.id)
                    ),
                    buildSpecification(criteria.getOrganizationId(), root ->
                        root.join(FunctionalLocation_.organization, JoinType.LEFT).get(Organization_.id)
                    ),
                    buildSpecification(criteria.getPlantSectionId(), root ->
                        root.join(FunctionalLocation_.plantSection, JoinType.LEFT).get(PlantSection_.id)
                    ),
                    buildSpecification(criteria.getPlantLocationId(), root ->
                        root.join(FunctionalLocation_.plantLocation, JoinType.LEFT).get(PlantLocation_.id)
                    ),
                    buildSpecification(criteria.getOwnerId(), root ->
                        root.join(FunctionalLocation_.owner, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getParentLocationId(), root ->
                        root.join(FunctionalLocation_.parentLocation, JoinType.LEFT).get(FunctionalLocation_.id)
                    ),
                    buildSpecification(criteria.getWorkTaskId(), root ->
                        root.join(FunctionalLocation_.workTasks, JoinType.LEFT).get(WorkTask_.id)
                    )
                )
            );
        }
        return specification;
    }
}
