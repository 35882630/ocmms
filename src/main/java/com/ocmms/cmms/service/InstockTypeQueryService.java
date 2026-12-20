package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.InstockType;
import com.ocmms.cmms.repository.InstockTypeRepository;
import com.ocmms.cmms.service.criteria.InstockTypeCriteria;
import com.ocmms.cmms.service.dto.InstockTypeDTO;
import com.ocmms.cmms.service.mapper.InstockTypeMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link InstockType} entities in the database.
 * The main input is a {@link InstockTypeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link InstockTypeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class InstockTypeQueryService extends QueryService<InstockType> {

    private static final Logger LOG = LoggerFactory.getLogger(InstockTypeQueryService.class);

    private final InstockTypeRepository instockTypeRepository;

    private final InstockTypeMapper instockTypeMapper;

    public InstockTypeQueryService(InstockTypeRepository instockTypeRepository, InstockTypeMapper instockTypeMapper) {
        this.instockTypeRepository = instockTypeRepository;
        this.instockTypeMapper = instockTypeMapper;
    }

    /**
     * Return a {@link Page} of {@link InstockTypeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<InstockTypeDTO> findByCriteria(InstockTypeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<InstockType> specification = createSpecification(criteria);
        return instockTypeRepository.findAll(specification, page).map(instockTypeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(InstockTypeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<InstockType> specification = createSpecification(criteria);
        return instockTypeRepository.count(specification);
    }

    /**
     * Function to convert {@link InstockTypeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<InstockType> createSpecification(InstockTypeCriteria criteria) {
        Specification<InstockType> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), InstockType_.id),
                    buildStringSpecification(criteria.getCode(), InstockType_.code),
                    buildStringSpecification(criteria.getDescription(), InstockType_.description),
                    buildStringSpecification(criteria.getCreatedBy(), InstockType_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), InstockType_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), InstockType_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), InstockType_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
