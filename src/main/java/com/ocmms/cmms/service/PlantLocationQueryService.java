package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.PlantLocation;
import com.ocmms.cmms.repository.PlantLocationRepository;
import com.ocmms.cmms.service.criteria.PlantLocationCriteria;
import com.ocmms.cmms.service.dto.PlantLocationDTO;
import com.ocmms.cmms.service.mapper.PlantLocationMapper;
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
 * Service for executing complex queries for {@link PlantLocation} entities in the database.
 * The main input is a {@link PlantLocationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link PlantLocationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PlantLocationQueryService extends QueryService<PlantLocation> {

    private static final Logger LOG = LoggerFactory.getLogger(PlantLocationQueryService.class);

    private final PlantLocationRepository plantLocationRepository;

    private final PlantLocationMapper plantLocationMapper;

    public PlantLocationQueryService(PlantLocationRepository plantLocationRepository, PlantLocationMapper plantLocationMapper) {
        this.plantLocationRepository = plantLocationRepository;
        this.plantLocationMapper = plantLocationMapper;
    }

    /**
     * Return a {@link Page} of {@link PlantLocationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PlantLocationDTO> findByCriteria(PlantLocationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<PlantLocation> specification = createSpecification(criteria);
        return plantLocationRepository.findAll(specification, page).map(plantLocationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PlantLocationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<PlantLocation> specification = createSpecification(criteria);
        return plantLocationRepository.count(specification);
    }

    /**
     * Function to convert {@link PlantLocationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<PlantLocation> createSpecification(PlantLocationCriteria criteria) {
        Specification<PlantLocation> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(PlantLocation_.organization, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), PlantLocation_.id),
                    buildStringSpecification(criteria.getCode(), PlantLocation_.code),
                    buildStringSpecification(criteria.getDescription(), PlantLocation_.description),
                    buildStringSpecification(criteria.getCreatedBy(), PlantLocation_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), PlantLocation_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), PlantLocation_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), PlantLocation_.lastModifiedDate),
                    buildSpecification(criteria.getOrganizationId(), root ->
                        root.join(PlantLocation_.organization, JoinType.LEFT).get(Organization_.id)
                    )
                )
            );
        }
        return specification;
    }
}
