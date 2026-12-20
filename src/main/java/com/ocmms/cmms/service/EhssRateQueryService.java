package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.EhssRate;
import com.ocmms.cmms.repository.EhssRateRepository;
import com.ocmms.cmms.service.criteria.EhssRateCriteria;
import com.ocmms.cmms.service.dto.EhssRateDTO;
import com.ocmms.cmms.service.mapper.EhssRateMapper;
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
 * Service for executing complex queries for {@link EhssRate} entities in the database.
 * The main input is a {@link EhssRateCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link EhssRateDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class EhssRateQueryService extends QueryService<EhssRate> {

    private static final Logger LOG = LoggerFactory.getLogger(EhssRateQueryService.class);

    private final EhssRateRepository ehssRateRepository;

    private final EhssRateMapper ehssRateMapper;

    public EhssRateQueryService(EhssRateRepository ehssRateRepository, EhssRateMapper ehssRateMapper) {
        this.ehssRateRepository = ehssRateRepository;
        this.ehssRateMapper = ehssRateMapper;
    }

    /**
     * Return a {@link Page} of {@link EhssRateDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<EhssRateDTO> findByCriteria(EhssRateCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<EhssRate> specification = createSpecification(criteria);
        return ehssRateRepository.findAll(specification, page).map(ehssRateMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(EhssRateCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<EhssRate> specification = createSpecification(criteria);
        return ehssRateRepository.count(specification);
    }

    /**
     * Function to convert {@link EhssRateCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<EhssRate> createSpecification(EhssRateCriteria criteria) {
        Specification<EhssRate> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(EhssRate_.uom, JoinType.LEFT);
                root.fetch(EhssRate_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), EhssRate_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), EhssRate_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), EhssRate_.resultValue),
                    buildStringSpecification(criteria.getMemo(), EhssRate_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), EhssRate_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), EhssRate_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), EhssRate_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), EhssRate_.lastModifiedDate),
                    buildSpecification(criteria.getUomId(), root -> root.join(EhssRate_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(EhssRate_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
