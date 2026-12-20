package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.OtDataSource;
import com.ocmms.cmms.repository.OtDataSourceRepository;
import com.ocmms.cmms.service.criteria.OtDataSourceCriteria;
import com.ocmms.cmms.service.dto.OtDataSourceDTO;
import com.ocmms.cmms.service.mapper.OtDataSourceMapper;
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
 * Service for executing complex queries for {@link OtDataSource} entities in the database.
 * The main input is a {@link OtDataSourceCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link OtDataSourceDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class OtDataSourceQueryService extends QueryService<OtDataSource> {

    private static final Logger LOG = LoggerFactory.getLogger(OtDataSourceQueryService.class);

    private final OtDataSourceRepository otDataSourceRepository;

    private final OtDataSourceMapper otDataSourceMapper;

    public OtDataSourceQueryService(OtDataSourceRepository otDataSourceRepository, OtDataSourceMapper otDataSourceMapper) {
        this.otDataSourceRepository = otDataSourceRepository;
        this.otDataSourceMapper = otDataSourceMapper;
    }

    /**
     * Return a {@link Page} of {@link OtDataSourceDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<OtDataSourceDTO> findByCriteria(OtDataSourceCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<OtDataSource> specification = createSpecification(criteria);
        return otDataSourceRepository.findAll(specification, page).map(otDataSourceMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(OtDataSourceCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<OtDataSource> specification = createSpecification(criteria);
        return otDataSourceRepository.count(specification);
    }

    /**
     * Function to convert {@link OtDataSourceCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<OtDataSource> createSpecification(OtDataSourceCriteria criteria) {
        Specification<OtDataSource> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(OtDataSource_.otDevice, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), OtDataSource_.id),
                    buildStringSpecification(criteria.getName(), OtDataSource_.name),
                    buildStringSpecification(criteria.getConnectionString(), OtDataSource_.connectionString),
                    buildStringSpecification(criteria.getDescription(), OtDataSource_.description),
                    buildStringSpecification(criteria.getCreatedBy(), OtDataSource_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), OtDataSource_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), OtDataSource_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), OtDataSource_.lastModifiedDate),
                    buildSpecification(criteria.getOtDeviceId(), root -> root.join(OtDataSource_.otDevice, JoinType.LEFT).get(OtDevice_.id))
                )
            );
        }
        return specification;
    }
}
