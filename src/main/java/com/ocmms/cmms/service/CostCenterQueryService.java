package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.CostCenter;
import com.ocmms.cmms.repository.CostCenterRepository;
import com.ocmms.cmms.service.criteria.CostCenterCriteria;
import com.ocmms.cmms.service.dto.CostCenterDTO;
import com.ocmms.cmms.service.mapper.CostCenterMapper;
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
 * Service for executing complex queries for {@link CostCenter} entities in the database.
 * The main input is a {@link CostCenterCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link CostCenterDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class CostCenterQueryService extends QueryService<CostCenter> {

    private static final Logger LOG = LoggerFactory.getLogger(CostCenterQueryService.class);

    private final CostCenterRepository costCenterRepository;

    private final CostCenterMapper costCenterMapper;

    public CostCenterQueryService(CostCenterRepository costCenterRepository, CostCenterMapper costCenterMapper) {
        this.costCenterRepository = costCenterRepository;
        this.costCenterMapper = costCenterMapper;
    }

    /**
     * Return a {@link Page} of {@link CostCenterDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<CostCenterDTO> findByCriteria(CostCenterCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<CostCenter> specification = createSpecification(criteria);
        return costCenterRepository.findAll(specification, page).map(costCenterMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(CostCenterCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<CostCenter> specification = createSpecification(criteria);
        return costCenterRepository.count(specification);
    }

    /**
     * Function to convert {@link CostCenterCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<CostCenter> createSpecification(CostCenterCriteria criteria) {
        Specification<CostCenter> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(CostCenter_.organization, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), CostCenter_.id),
                    buildStringSpecification(criteria.getCode(), CostCenter_.code),
                    buildStringSpecification(criteria.getDescription(), CostCenter_.description),
                    buildStringSpecification(criteria.getCreatedBy(), CostCenter_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), CostCenter_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), CostCenter_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), CostCenter_.lastModifiedDate),
                    buildSpecification(criteria.getOrganizationId(), root ->
                        root.join(CostCenter_.organization, JoinType.LEFT).get(Organization_.id)
                    )
                )
            );
        }
        return specification;
    }
}
