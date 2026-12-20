package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.QualityRate;
import com.ocmms.cmms.repository.QualityRateRepository;
import com.ocmms.cmms.service.criteria.QualityRateCriteria;
import com.ocmms.cmms.service.dto.QualityRateDTO;
import com.ocmms.cmms.service.mapper.QualityRateMapper;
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
 * Service for executing complex queries for {@link QualityRate} entities in the database.
 * The main input is a {@link QualityRateCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link QualityRateDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class QualityRateQueryService extends QueryService<QualityRate> {

    private static final Logger LOG = LoggerFactory.getLogger(QualityRateQueryService.class);

    private final QualityRateRepository qualityRateRepository;

    private final QualityRateMapper qualityRateMapper;

    public QualityRateQueryService(QualityRateRepository qualityRateRepository, QualityRateMapper qualityRateMapper) {
        this.qualityRateRepository = qualityRateRepository;
        this.qualityRateMapper = qualityRateMapper;
    }

    /**
     * Return a {@link Page} of {@link QualityRateDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<QualityRateDTO> findByCriteria(QualityRateCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<QualityRate> specification = createSpecification(criteria);
        return qualityRateRepository.findAll(specification, page).map(qualityRateMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(QualityRateCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<QualityRate> specification = createSpecification(criteria);
        return qualityRateRepository.count(specification);
    }

    /**
     * Function to convert {@link QualityRateCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<QualityRate> createSpecification(QualityRateCriteria criteria) {
        Specification<QualityRate> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(QualityRate_.uom, JoinType.LEFT);
                root.fetch(QualityRate_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), QualityRate_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), QualityRate_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), QualityRate_.resultValue),
                    buildStringSpecification(criteria.getMemo(), QualityRate_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), QualityRate_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), QualityRate_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), QualityRate_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), QualityRate_.lastModifiedDate),
                    buildSpecification(criteria.getUomId(), root -> root.join(QualityRate_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(QualityRate_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
