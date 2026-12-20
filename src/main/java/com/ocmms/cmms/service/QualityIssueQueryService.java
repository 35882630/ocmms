package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.QualityIssue;
import com.ocmms.cmms.repository.QualityIssueRepository;
import com.ocmms.cmms.service.criteria.QualityIssueCriteria;
import com.ocmms.cmms.service.dto.QualityIssueDTO;
import com.ocmms.cmms.service.mapper.QualityIssueMapper;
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
 * Service for executing complex queries for {@link QualityIssue} entities in the database.
 * The main input is a {@link QualityIssueCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link QualityIssueDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class QualityIssueQueryService extends QueryService<QualityIssue> {

    private static final Logger LOG = LoggerFactory.getLogger(QualityIssueQueryService.class);

    private final QualityIssueRepository qualityIssueRepository;

    private final QualityIssueMapper qualityIssueMapper;

    public QualityIssueQueryService(QualityIssueRepository qualityIssueRepository, QualityIssueMapper qualityIssueMapper) {
        this.qualityIssueRepository = qualityIssueRepository;
        this.qualityIssueMapper = qualityIssueMapper;
    }

    /**
     * Return a {@link Page} of {@link QualityIssueDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<QualityIssueDTO> findByCriteria(QualityIssueCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<QualityIssue> specification = createSpecification(criteria);
        return qualityIssueRepository.findAll(specification, page).map(qualityIssueMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(QualityIssueCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<QualityIssue> specification = createSpecification(criteria);
        return qualityIssueRepository.count(specification);
    }

    /**
     * Function to convert {@link QualityIssueCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<QualityIssue> createSpecification(QualityIssueCriteria criteria) {
        Specification<QualityIssue> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(QualityIssue_.uom, JoinType.LEFT);
                root.fetch(QualityIssue_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), QualityIssue_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), QualityIssue_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), QualityIssue_.resultValue),
                    buildStringSpecification(criteria.getMemo(), QualityIssue_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), QualityIssue_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), QualityIssue_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), QualityIssue_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), QualityIssue_.lastModifiedDate),
                    buildSpecification(criteria.getUomId(), root -> root.join(QualityIssue_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(QualityIssue_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
