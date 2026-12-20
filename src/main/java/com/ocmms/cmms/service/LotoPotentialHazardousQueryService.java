package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.LotoPotentialHazardous;
import com.ocmms.cmms.repository.LotoPotentialHazardousRepository;
import com.ocmms.cmms.service.criteria.LotoPotentialHazardousCriteria;
import com.ocmms.cmms.service.dto.LotoPotentialHazardousDTO;
import com.ocmms.cmms.service.mapper.LotoPotentialHazardousMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link LotoPotentialHazardous} entities in the database.
 * The main input is a {@link LotoPotentialHazardousCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link LotoPotentialHazardousDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class LotoPotentialHazardousQueryService extends QueryService<LotoPotentialHazardous> {

    private static final Logger LOG = LoggerFactory.getLogger(LotoPotentialHazardousQueryService.class);

    private final LotoPotentialHazardousRepository lotoPotentialHazardousRepository;

    private final LotoPotentialHazardousMapper lotoPotentialHazardousMapper;

    public LotoPotentialHazardousQueryService(
        LotoPotentialHazardousRepository lotoPotentialHazardousRepository,
        LotoPotentialHazardousMapper lotoPotentialHazardousMapper
    ) {
        this.lotoPotentialHazardousRepository = lotoPotentialHazardousRepository;
        this.lotoPotentialHazardousMapper = lotoPotentialHazardousMapper;
    }

    /**
     * Return a {@link Page} of {@link LotoPotentialHazardousDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<LotoPotentialHazardousDTO> findByCriteria(LotoPotentialHazardousCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<LotoPotentialHazardous> specification = createSpecification(criteria);
        return lotoPotentialHazardousRepository.findAll(specification, page).map(lotoPotentialHazardousMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(LotoPotentialHazardousCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<LotoPotentialHazardous> specification = createSpecification(criteria);
        return lotoPotentialHazardousRepository.count(specification);
    }

    /**
     * Function to convert {@link LotoPotentialHazardousCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<LotoPotentialHazardous> createSpecification(LotoPotentialHazardousCriteria criteria) {
        Specification<LotoPotentialHazardous> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), LotoPotentialHazardous_.id),
                    buildStringSpecification(criteria.getCode(), LotoPotentialHazardous_.code),
                    buildStringSpecification(criteria.getDescription(), LotoPotentialHazardous_.description),
                    buildStringSpecification(criteria.getCreatedBy(), LotoPotentialHazardous_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), LotoPotentialHazardous_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), LotoPotentialHazardous_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), LotoPotentialHazardous_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
