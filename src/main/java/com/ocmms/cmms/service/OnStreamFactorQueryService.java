package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.OnStreamFactor;
import com.ocmms.cmms.repository.OnStreamFactorRepository;
import com.ocmms.cmms.service.criteria.OnStreamFactorCriteria;
import com.ocmms.cmms.service.dto.OnStreamFactorDTO;
import com.ocmms.cmms.service.mapper.OnStreamFactorMapper;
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
 * Service for executing complex queries for {@link OnStreamFactor} entities in the database.
 * The main input is a {@link OnStreamFactorCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link OnStreamFactorDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class OnStreamFactorQueryService extends QueryService<OnStreamFactor> {

    private static final Logger LOG = LoggerFactory.getLogger(OnStreamFactorQueryService.class);

    private final OnStreamFactorRepository onStreamFactorRepository;

    private final OnStreamFactorMapper onStreamFactorMapper;

    public OnStreamFactorQueryService(OnStreamFactorRepository onStreamFactorRepository, OnStreamFactorMapper onStreamFactorMapper) {
        this.onStreamFactorRepository = onStreamFactorRepository;
        this.onStreamFactorMapper = onStreamFactorMapper;
    }

    /**
     * Return a {@link Page} of {@link OnStreamFactorDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<OnStreamFactorDTO> findByCriteria(OnStreamFactorCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<OnStreamFactor> specification = createSpecification(criteria);
        return onStreamFactorRepository.findAll(specification, page).map(onStreamFactorMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(OnStreamFactorCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<OnStreamFactor> specification = createSpecification(criteria);
        return onStreamFactorRepository.count(specification);
    }

    /**
     * Function to convert {@link OnStreamFactorCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<OnStreamFactor> createSpecification(OnStreamFactorCriteria criteria) {
        Specification<OnStreamFactor> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(OnStreamFactor_.uom, JoinType.LEFT);
                root.fetch(OnStreamFactor_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), OnStreamFactor_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), OnStreamFactor_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), OnStreamFactor_.resultValue),
                    buildStringSpecification(criteria.getMemo(), OnStreamFactor_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), OnStreamFactor_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), OnStreamFactor_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), OnStreamFactor_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), OnStreamFactor_.lastModifiedDate),
                    buildSpecification(criteria.getUomId(), root -> root.join(OnStreamFactor_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(OnStreamFactor_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
