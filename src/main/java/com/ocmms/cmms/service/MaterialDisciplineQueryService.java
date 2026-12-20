package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MaterialDiscipline;
import com.ocmms.cmms.repository.MaterialDisciplineRepository;
import com.ocmms.cmms.service.criteria.MaterialDisciplineCriteria;
import com.ocmms.cmms.service.dto.MaterialDisciplineDTO;
import com.ocmms.cmms.service.mapper.MaterialDisciplineMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link MaterialDiscipline} entities in the database.
 * The main input is a {@link MaterialDisciplineCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MaterialDisciplineDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MaterialDisciplineQueryService extends QueryService<MaterialDiscipline> {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialDisciplineQueryService.class);

    private final MaterialDisciplineRepository materialDisciplineRepository;

    private final MaterialDisciplineMapper materialDisciplineMapper;

    public MaterialDisciplineQueryService(
        MaterialDisciplineRepository materialDisciplineRepository,
        MaterialDisciplineMapper materialDisciplineMapper
    ) {
        this.materialDisciplineRepository = materialDisciplineRepository;
        this.materialDisciplineMapper = materialDisciplineMapper;
    }

    /**
     * Return a {@link Page} of {@link MaterialDisciplineDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MaterialDisciplineDTO> findByCriteria(MaterialDisciplineCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MaterialDiscipline> specification = createSpecification(criteria);
        return materialDisciplineRepository.findAll(specification, page).map(materialDisciplineMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MaterialDisciplineCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MaterialDiscipline> specification = createSpecification(criteria);
        return materialDisciplineRepository.count(specification);
    }

    /**
     * Function to convert {@link MaterialDisciplineCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MaterialDiscipline> createSpecification(MaterialDisciplineCriteria criteria) {
        Specification<MaterialDiscipline> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MaterialDiscipline_.id),
                    buildStringSpecification(criteria.getCode(), MaterialDiscipline_.code),
                    buildStringSpecification(criteria.getDescription(), MaterialDiscipline_.description),
                    buildStringSpecification(criteria.getCreatedBy(), MaterialDiscipline_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), MaterialDiscipline_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), MaterialDiscipline_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), MaterialDiscipline_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
