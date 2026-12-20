package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.PpeType;
import com.ocmms.cmms.repository.PpeTypeRepository;
import com.ocmms.cmms.service.criteria.PpeTypeCriteria;
import com.ocmms.cmms.service.dto.PpeTypeDTO;
import com.ocmms.cmms.service.mapper.PpeTypeMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link PpeType} entities in the database.
 * The main input is a {@link PpeTypeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link PpeTypeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PpeTypeQueryService extends QueryService<PpeType> {

    private static final Logger LOG = LoggerFactory.getLogger(PpeTypeQueryService.class);

    private final PpeTypeRepository ppeTypeRepository;

    private final PpeTypeMapper ppeTypeMapper;

    public PpeTypeQueryService(PpeTypeRepository ppeTypeRepository, PpeTypeMapper ppeTypeMapper) {
        this.ppeTypeRepository = ppeTypeRepository;
        this.ppeTypeMapper = ppeTypeMapper;
    }

    /**
     * Return a {@link Page} of {@link PpeTypeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PpeTypeDTO> findByCriteria(PpeTypeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<PpeType> specification = createSpecification(criteria);
        return ppeTypeRepository.findAll(specification, page).map(ppeTypeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PpeTypeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<PpeType> specification = createSpecification(criteria);
        return ppeTypeRepository.count(specification);
    }

    /**
     * Function to convert {@link PpeTypeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<PpeType> createSpecification(PpeTypeCriteria criteria) {
        Specification<PpeType> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), PpeType_.id),
                    buildStringSpecification(criteria.getPpeCode(), PpeType_.ppeCode),
                    buildStringSpecification(criteria.getName(), PpeType_.name),
                    buildSpecification(criteria.getCategory(), PpeType_.category),
                    buildStringSpecification(criteria.getDescription(), PpeType_.description),
                    buildStringSpecification(criteria.getStandard(), PpeType_.standard),
                    buildSpecification(criteria.getActive(), PpeType_.active),
                    buildStringSpecification(criteria.getCreatedBy(), PpeType_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), PpeType_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), PpeType_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), PpeType_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
