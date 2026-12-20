package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.AbcIndicator;
import com.ocmms.cmms.repository.AbcIndicatorRepository;
import com.ocmms.cmms.service.criteria.AbcIndicatorCriteria;
import com.ocmms.cmms.service.dto.AbcIndicatorDTO;
import com.ocmms.cmms.service.mapper.AbcIndicatorMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link AbcIndicator} entities in the database.
 * The main input is a {@link AbcIndicatorCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AbcIndicatorDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AbcIndicatorQueryService extends QueryService<AbcIndicator> {

    private static final Logger LOG = LoggerFactory.getLogger(AbcIndicatorQueryService.class);

    private final AbcIndicatorRepository abcIndicatorRepository;

    private final AbcIndicatorMapper abcIndicatorMapper;

    public AbcIndicatorQueryService(AbcIndicatorRepository abcIndicatorRepository, AbcIndicatorMapper abcIndicatorMapper) {
        this.abcIndicatorRepository = abcIndicatorRepository;
        this.abcIndicatorMapper = abcIndicatorMapper;
    }

    /**
     * Return a {@link Page} of {@link AbcIndicatorDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AbcIndicatorDTO> findByCriteria(AbcIndicatorCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AbcIndicator> specification = createSpecification(criteria);
        return abcIndicatorRepository.findAll(specification, page).map(abcIndicatorMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AbcIndicatorCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<AbcIndicator> specification = createSpecification(criteria);
        return abcIndicatorRepository.count(specification);
    }

    /**
     * Function to convert {@link AbcIndicatorCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AbcIndicator> createSpecification(AbcIndicatorCriteria criteria) {
        Specification<AbcIndicator> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), AbcIndicator_.id),
                    buildStringSpecification(criteria.getRiskLevel(), AbcIndicator_.riskLevel),
                    buildStringSpecification(criteria.getDescription(), AbcIndicator_.description),
                    buildStringSpecification(criteria.getStatus(), AbcIndicator_.status),
                    buildStringSpecification(criteria.getIndicator(), AbcIndicator_.indicator),
                    buildStringSpecification(criteria.getCreatedBy(), AbcIndicator_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), AbcIndicator_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), AbcIndicator_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), AbcIndicator_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
