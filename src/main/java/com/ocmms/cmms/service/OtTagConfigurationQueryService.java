package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.OtTagConfiguration;
import com.ocmms.cmms.repository.OtTagConfigurationRepository;
import com.ocmms.cmms.service.criteria.OtTagConfigurationCriteria;
import com.ocmms.cmms.service.dto.OtTagConfigurationDTO;
import com.ocmms.cmms.service.mapper.OtTagConfigurationMapper;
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
 * Service for executing complex queries for {@link OtTagConfiguration} entities in the database.
 * The main input is a {@link OtTagConfigurationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link OtTagConfigurationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class OtTagConfigurationQueryService extends QueryService<OtTagConfiguration> {

    private static final Logger LOG = LoggerFactory.getLogger(OtTagConfigurationQueryService.class);

    private final OtTagConfigurationRepository otTagConfigurationRepository;

    private final OtTagConfigurationMapper otTagConfigurationMapper;

    public OtTagConfigurationQueryService(
        OtTagConfigurationRepository otTagConfigurationRepository,
        OtTagConfigurationMapper otTagConfigurationMapper
    ) {
        this.otTagConfigurationRepository = otTagConfigurationRepository;
        this.otTagConfigurationMapper = otTagConfigurationMapper;
    }

    /**
     * Return a {@link Page} of {@link OtTagConfigurationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<OtTagConfigurationDTO> findByCriteria(OtTagConfigurationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<OtTagConfiguration> specification = createSpecification(criteria);
        return otTagConfigurationRepository.findAll(specification, page).map(otTagConfigurationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(OtTagConfigurationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<OtTagConfiguration> specification = createSpecification(criteria);
        return otTagConfigurationRepository.count(specification);
    }

    /**
     * Function to convert {@link OtTagConfigurationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<OtTagConfiguration> createSpecification(OtTagConfigurationCriteria criteria) {
        Specification<OtTagConfiguration> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(OtTagConfiguration_.dataSource, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), OtTagConfiguration_.id),
                    buildStringSpecification(criteria.getTagName(), OtTagConfiguration_.tagName),
                    buildStringSpecification(criteria.getTagAddress(), OtTagConfiguration_.tagAddress),
                    buildSpecification(criteria.getTagType(), OtTagConfiguration_.tagType),
                    buildStringSpecification(criteria.getUnit(), OtTagConfiguration_.unit),
                    buildRangeSpecification(criteria.getGain(), OtTagConfiguration_.gain),
                    buildRangeSpecification(criteria.getQuantity(), OtTagConfiguration_.quantity),
                    buildStringSpecification(criteria.getValueRange(), OtTagConfiguration_.valueRange),
                    buildStringSpecification(criteria.getDescription(), OtTagConfiguration_.description),
                    buildStringSpecification(criteria.getSingleValue(), OtTagConfiguration_.singleValue),
                    buildStringSpecification(criteria.getCapacity(), OtTagConfiguration_.capacity),
                    buildStringSpecification(criteria.getDataType(), OtTagConfiguration_.dataType),
                    buildStringSpecification(criteria.getCreatedBy(), OtTagConfiguration_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), OtTagConfiguration_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), OtTagConfiguration_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), OtTagConfiguration_.lastModifiedDate),
                    buildSpecification(criteria.getDataSourceId(), root ->
                        root.join(OtTagConfiguration_.dataSource, JoinType.LEFT).get(OtDataSource_.id)
                    )
                )
            );
        }
        return specification;
    }
}
