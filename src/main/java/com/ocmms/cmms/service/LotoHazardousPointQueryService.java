package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.LotoHazardousPoint;
import com.ocmms.cmms.repository.LotoHazardousPointRepository;
import com.ocmms.cmms.service.criteria.LotoHazardousPointCriteria;
import com.ocmms.cmms.service.dto.LotoHazardousPointDTO;
import com.ocmms.cmms.service.mapper.LotoHazardousPointMapper;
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
 * Service for executing complex queries for {@link LotoHazardousPoint} entities in the database.
 * The main input is a {@link LotoHazardousPointCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link LotoHazardousPointDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class LotoHazardousPointQueryService extends QueryService<LotoHazardousPoint> {

    private static final Logger LOG = LoggerFactory.getLogger(LotoHazardousPointQueryService.class);

    private final LotoHazardousPointRepository lotoHazardousPointRepository;

    private final LotoHazardousPointMapper lotoHazardousPointMapper;

    public LotoHazardousPointQueryService(
        LotoHazardousPointRepository lotoHazardousPointRepository,
        LotoHazardousPointMapper lotoHazardousPointMapper
    ) {
        this.lotoHazardousPointRepository = lotoHazardousPointRepository;
        this.lotoHazardousPointMapper = lotoHazardousPointMapper;
    }

    /**
     * Return a {@link Page} of {@link LotoHazardousPointDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<LotoHazardousPointDTO> findByCriteria(LotoHazardousPointCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<LotoHazardousPoint> specification = createSpecification(criteria);
        return lotoHazardousPointRepository
            .fetchBagRelationships(lotoHazardousPointRepository.findAll(specification, page))
            .map(lotoHazardousPointMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(LotoHazardousPointCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<LotoHazardousPoint> specification = createSpecification(criteria);
        return lotoHazardousPointRepository.count(specification);
    }

    /**
     * Function to convert {@link LotoHazardousPointCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<LotoHazardousPoint> createSpecification(LotoHazardousPointCriteria criteria) {
        Specification<LotoHazardousPoint> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(LotoHazardousPoint_.lotoPotentialHazardous, JoinType.LEFT);
                root.fetch(LotoHazardousPoint_.developedBy, JoinType.LEFT);
                root.fetch(LotoHazardousPoint_.reviewedBy, JoinType.LEFT);
                root.fetch(LotoHazardousPoint_.releasedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), LotoHazardousPoint_.id),
                    buildStringSpecification(criteria.getLocation(), LotoHazardousPoint_.location),
                    buildStringSpecification(criteria.getMethod(), LotoHazardousPoint_.method),
                    buildStringSpecification(criteria.getNote(), LotoHazardousPoint_.note),
                    buildStringSpecification(criteria.getPointTag(), LotoHazardousPoint_.pointTag),
                    buildStringSpecification(criteria.getVerification(), LotoHazardousPoint_.verification),
                    buildStringSpecification(criteria.getEnergyDimension(), LotoHazardousPoint_.energyDimension),
                    buildStringSpecification(criteria.getEnergyRelease(), LotoHazardousPoint_.energyRelease),
                    buildSpecification(criteria.getStatus(), LotoHazardousPoint_.status),
                    buildRangeSpecification(criteria.getVersion(), LotoHazardousPoint_.version),
                    buildStringSpecification(criteria.getCreatedBy(), LotoHazardousPoint_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), LotoHazardousPoint_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), LotoHazardousPoint_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), LotoHazardousPoint_.lastModifiedDate),
                    buildSpecification(criteria.getLotoPotentialHazardousId(), root ->
                        root.join(LotoHazardousPoint_.lotoPotentialHazardous, JoinType.LEFT).get(LotoPotentialHazardous_.id)
                    ),
                    buildSpecification(criteria.getDevelopedById(), root ->
                        root.join(LotoHazardousPoint_.developedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getReviewedById(), root ->
                        root.join(LotoHazardousPoint_.reviewedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getReleasedById(), root ->
                        root.join(LotoHazardousPoint_.releasedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getLotoLabelInformationId(), root ->
                        root.join(LotoHazardousPoint_.lotoLabelInformations, JoinType.LEFT).get(LotoLabelInformation_.id)
                    )
                )
            );
        }
        return specification;
    }
}
