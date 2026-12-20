package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.EffectiveCapability;
import com.ocmms.cmms.repository.EffectiveCapabilityRepository;
import com.ocmms.cmms.service.criteria.EffectiveCapabilityCriteria;
import com.ocmms.cmms.service.dto.EffectiveCapabilityDTO;
import com.ocmms.cmms.service.mapper.EffectiveCapabilityMapper;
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
 * Service for executing complex queries for {@link EffectiveCapability} entities in the database.
 * The main input is a {@link EffectiveCapabilityCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link EffectiveCapabilityDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class EffectiveCapabilityQueryService extends QueryService<EffectiveCapability> {

    private static final Logger LOG = LoggerFactory.getLogger(EffectiveCapabilityQueryService.class);

    private final EffectiveCapabilityRepository effectiveCapabilityRepository;

    private final EffectiveCapabilityMapper effectiveCapabilityMapper;

    public EffectiveCapabilityQueryService(
        EffectiveCapabilityRepository effectiveCapabilityRepository,
        EffectiveCapabilityMapper effectiveCapabilityMapper
    ) {
        this.effectiveCapabilityRepository = effectiveCapabilityRepository;
        this.effectiveCapabilityMapper = effectiveCapabilityMapper;
    }

    /**
     * Return a {@link Page} of {@link EffectiveCapabilityDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<EffectiveCapabilityDTO> findByCriteria(EffectiveCapabilityCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<EffectiveCapability> specification = createSpecification(criteria);
        return effectiveCapabilityRepository.findAll(specification, page).map(effectiveCapabilityMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(EffectiveCapabilityCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<EffectiveCapability> specification = createSpecification(criteria);
        return effectiveCapabilityRepository.count(specification);
    }

    /**
     * Function to convert {@link EffectiveCapabilityCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<EffectiveCapability> createSpecification(EffectiveCapabilityCriteria criteria) {
        Specification<EffectiveCapability> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(EffectiveCapability_.uom, JoinType.LEFT);
                root.fetch(EffectiveCapability_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), EffectiveCapability_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), EffectiveCapability_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), EffectiveCapability_.resultValue),
                    buildStringSpecification(criteria.getMemo(), EffectiveCapability_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), EffectiveCapability_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), EffectiveCapability_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), EffectiveCapability_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), EffectiveCapability_.lastModifiedDate),
                    buildSpecification(criteria.getUomId(), root ->
                        root.join(EffectiveCapability_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)
                    ),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(EffectiveCapability_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
