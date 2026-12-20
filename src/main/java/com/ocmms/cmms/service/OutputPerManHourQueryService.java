package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.OutputPerManHour;
import com.ocmms.cmms.repository.OutputPerManHourRepository;
import com.ocmms.cmms.service.criteria.OutputPerManHourCriteria;
import com.ocmms.cmms.service.dto.OutputPerManHourDTO;
import com.ocmms.cmms.service.mapper.OutputPerManHourMapper;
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
 * Service for executing complex queries for {@link OutputPerManHour} entities in the database.
 * The main input is a {@link OutputPerManHourCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link OutputPerManHourDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class OutputPerManHourQueryService extends QueryService<OutputPerManHour> {

    private static final Logger LOG = LoggerFactory.getLogger(OutputPerManHourQueryService.class);

    private final OutputPerManHourRepository outputPerManHourRepository;

    private final OutputPerManHourMapper outputPerManHourMapper;

    public OutputPerManHourQueryService(
        OutputPerManHourRepository outputPerManHourRepository,
        OutputPerManHourMapper outputPerManHourMapper
    ) {
        this.outputPerManHourRepository = outputPerManHourRepository;
        this.outputPerManHourMapper = outputPerManHourMapper;
    }

    /**
     * Return a {@link Page} of {@link OutputPerManHourDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<OutputPerManHourDTO> findByCriteria(OutputPerManHourCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<OutputPerManHour> specification = createSpecification(criteria);
        return outputPerManHourRepository.findAll(specification, page).map(outputPerManHourMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(OutputPerManHourCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<OutputPerManHour> specification = createSpecification(criteria);
        return outputPerManHourRepository.count(specification);
    }

    /**
     * Function to convert {@link OutputPerManHourCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<OutputPerManHour> createSpecification(OutputPerManHourCriteria criteria) {
        Specification<OutputPerManHour> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(OutputPerManHour_.uom, JoinType.LEFT);
                root.fetch(OutputPerManHour_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), OutputPerManHour_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), OutputPerManHour_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), OutputPerManHour_.resultValue),
                    buildStringSpecification(criteria.getMemo(), OutputPerManHour_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), OutputPerManHour_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), OutputPerManHour_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), OutputPerManHour_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), OutputPerManHour_.lastModifiedDate),
                    buildSpecification(criteria.getUomId(), root -> root.join(OutputPerManHour_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(OutputPerManHour_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
