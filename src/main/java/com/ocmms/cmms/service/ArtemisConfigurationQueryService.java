package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ArtemisConfiguration;
import com.ocmms.cmms.repository.ArtemisConfigurationRepository;
import com.ocmms.cmms.service.criteria.ArtemisConfigurationCriteria;
import com.ocmms.cmms.service.dto.ArtemisConfigurationDTO;
import com.ocmms.cmms.service.mapper.ArtemisConfigurationMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link ArtemisConfiguration} entities in the database.
 * The main input is a {@link ArtemisConfigurationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ArtemisConfigurationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ArtemisConfigurationQueryService extends QueryService<ArtemisConfiguration> {

    private static final Logger LOG = LoggerFactory.getLogger(ArtemisConfigurationQueryService.class);

    private final ArtemisConfigurationRepository artemisConfigurationRepository;

    private final ArtemisConfigurationMapper artemisConfigurationMapper;

    public ArtemisConfigurationQueryService(
        ArtemisConfigurationRepository artemisConfigurationRepository,
        ArtemisConfigurationMapper artemisConfigurationMapper
    ) {
        this.artemisConfigurationRepository = artemisConfigurationRepository;
        this.artemisConfigurationMapper = artemisConfigurationMapper;
    }

    /**
     * Return a {@link Page} of {@link ArtemisConfigurationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ArtemisConfigurationDTO> findByCriteria(ArtemisConfigurationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ArtemisConfiguration> specification = createSpecification(criteria);
        return artemisConfigurationRepository.findAll(specification, page).map(artemisConfigurationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ArtemisConfigurationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ArtemisConfiguration> specification = createSpecification(criteria);
        return artemisConfigurationRepository.count(specification);
    }

    /**
     * Function to convert {@link ArtemisConfigurationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ArtemisConfiguration> createSpecification(ArtemisConfigurationCriteria criteria) {
        Specification<ArtemisConfiguration> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ArtemisConfiguration_.id),
                    buildStringSpecification(criteria.getPath(), ArtemisConfiguration_.path),
                    buildStringSpecification(criteria.getHost(), ArtemisConfiguration_.host),
                    buildStringSpecification(criteria.getAppKey(), ArtemisConfiguration_.appKey),
                    buildStringSpecification(criteria.getAppSecret(), ArtemisConfiguration_.appSecret),
                    buildStringSpecification(criteria.getPageSize(), ArtemisConfiguration_.pageSize),
                    buildSpecification(criteria.getEnabled(), ArtemisConfiguration_.enabled),
                    buildStringSpecification(criteria.getCreatedBy(), ArtemisConfiguration_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ArtemisConfiguration_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ArtemisConfiguration_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ArtemisConfiguration_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
