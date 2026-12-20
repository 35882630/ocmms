package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.repository.PlantSectionRepository;
import com.ocmms.cmms.service.criteria.PlantSectionCriteria;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
import com.ocmms.cmms.service.mapper.PlantSectionMapper;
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
 * Service for executing complex queries for {@link PlantSection} entities in the database.
 * The main input is a {@link PlantSectionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link PlantSectionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PlantSectionQueryService extends QueryService<PlantSection> {

    private static final Logger LOG = LoggerFactory.getLogger(PlantSectionQueryService.class);

    private final PlantSectionRepository plantSectionRepository;

    private final PlantSectionMapper plantSectionMapper;

    public PlantSectionQueryService(PlantSectionRepository plantSectionRepository, PlantSectionMapper plantSectionMapper) {
        this.plantSectionRepository = plantSectionRepository;
        this.plantSectionMapper = plantSectionMapper;
    }

    /**
     * Return a {@link Page} of {@link PlantSectionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PlantSectionDTO> findByCriteria(PlantSectionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<PlantSection> specification = createSpecification(criteria);
        return plantSectionRepository.findAll(specification, page).map(plantSectionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PlantSectionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<PlantSection> specification = createSpecification(criteria);
        return plantSectionRepository.count(specification);
    }

    /**
     * Function to convert {@link PlantSectionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<PlantSection> createSpecification(PlantSectionCriteria criteria) {
        Specification<PlantSection> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(PlantSection_.organization, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), PlantSection_.id),
                    buildStringSpecification(criteria.getDescription(), PlantSection_.description),
                    buildStringSpecification(criteria.getCode(), PlantSection_.code),
                    buildStringSpecification(criteria.getSectionPhoneNumber(), PlantSection_.sectionPhoneNumber),
                    buildStringSpecification(criteria.getMemo(), PlantSection_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), PlantSection_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), PlantSection_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), PlantSection_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), PlantSection_.lastModifiedDate),
                    buildSpecification(criteria.getOrganizationId(), root ->
                        root.join(PlantSection_.organization, JoinType.LEFT).get(Organization_.id)
                    )
                )
            );
        }
        return specification;
    }
}
