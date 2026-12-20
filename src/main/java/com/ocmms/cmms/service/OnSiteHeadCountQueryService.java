package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.OnSiteHeadCount;
import com.ocmms.cmms.repository.OnSiteHeadCountRepository;
import com.ocmms.cmms.service.criteria.OnSiteHeadCountCriteria;
import com.ocmms.cmms.service.dto.OnSiteHeadCountDTO;
import com.ocmms.cmms.service.mapper.OnSiteHeadCountMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link OnSiteHeadCount} entities in the database.
 * The main input is a {@link OnSiteHeadCountCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link OnSiteHeadCountDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class OnSiteHeadCountQueryService extends QueryService<OnSiteHeadCount> {

    private static final Logger LOG = LoggerFactory.getLogger(OnSiteHeadCountQueryService.class);

    private final OnSiteHeadCountRepository onSiteHeadCountRepository;

    private final OnSiteHeadCountMapper onSiteHeadCountMapper;

    public OnSiteHeadCountQueryService(OnSiteHeadCountRepository onSiteHeadCountRepository, OnSiteHeadCountMapper onSiteHeadCountMapper) {
        this.onSiteHeadCountRepository = onSiteHeadCountRepository;
        this.onSiteHeadCountMapper = onSiteHeadCountMapper;
    }

    /**
     * Return a {@link Page} of {@link OnSiteHeadCountDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<OnSiteHeadCountDTO> findByCriteria(OnSiteHeadCountCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<OnSiteHeadCount> specification = createSpecification(criteria);
        return onSiteHeadCountRepository.findAll(specification, page).map(onSiteHeadCountMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(OnSiteHeadCountCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<OnSiteHeadCount> specification = createSpecification(criteria);
        return onSiteHeadCountRepository.count(specification);
    }

    /**
     * Function to convert {@link OnSiteHeadCountCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<OnSiteHeadCount> createSpecification(OnSiteHeadCountCriteria criteria) {
        Specification<OnSiteHeadCount> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), OnSiteHeadCount_.id),
                    buildStringSpecification(criteria.getOrgIndexCode(), OnSiteHeadCount_.orgIndexCode),
                    buildStringSpecification(criteria.getOrgGroupName(), OnSiteHeadCount_.orgGroupName),
                    buildStringSpecification(criteria.getOrgName(), OnSiteHeadCount_.orgName),
                    buildSpecification(criteria.getPersonType(), OnSiteHeadCount_.personType),
                    buildRangeSpecification(criteria.getOrgCount(), OnSiteHeadCount_.orgCount),
                    buildStringSpecification(criteria.getMemo(), OnSiteHeadCount_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), OnSiteHeadCount_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), OnSiteHeadCount_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), OnSiteHeadCount_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), OnSiteHeadCount_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
