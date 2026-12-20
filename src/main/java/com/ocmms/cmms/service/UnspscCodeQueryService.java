package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.UnspscCode;
import com.ocmms.cmms.repository.UnspscCodeRepository;
import com.ocmms.cmms.service.criteria.UnspscCodeCriteria;
import com.ocmms.cmms.service.dto.UnspscCodeDTO;
import com.ocmms.cmms.service.mapper.UnspscCodeMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link UnspscCode} entities in the database.
 * The main input is a {@link UnspscCodeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link UnspscCodeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class UnspscCodeQueryService extends QueryService<UnspscCode> {

    private static final Logger LOG = LoggerFactory.getLogger(UnspscCodeQueryService.class);

    private final UnspscCodeRepository unspscCodeRepository;

    private final UnspscCodeMapper unspscCodeMapper;

    public UnspscCodeQueryService(UnspscCodeRepository unspscCodeRepository, UnspscCodeMapper unspscCodeMapper) {
        this.unspscCodeRepository = unspscCodeRepository;
        this.unspscCodeMapper = unspscCodeMapper;
    }

    /**
     * Return a {@link Page} of {@link UnspscCodeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<UnspscCodeDTO> findByCriteria(UnspscCodeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<UnspscCode> specification = createSpecification(criteria);
        return unspscCodeRepository.findAll(specification, page).map(unspscCodeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(UnspscCodeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<UnspscCode> specification = createSpecification(criteria);
        return unspscCodeRepository.count(specification);
    }

    /**
     * Function to convert {@link UnspscCodeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<UnspscCode> createSpecification(UnspscCodeCriteria criteria) {
        Specification<UnspscCode> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), UnspscCode_.id),
                    buildStringSpecification(criteria.getCode(), UnspscCode_.code),
                    buildStringSpecification(criteria.getChineseDescription(), UnspscCode_.chineseDescription),
                    buildStringSpecification(criteria.getEnglishDescription(), UnspscCode_.englishDescription),
                    buildStringSpecification(criteria.getMemo(), UnspscCode_.memo),
                    buildSpecification(criteria.getRoot(), UnspscCode_.root),
                    buildStringSpecification(criteria.getCreatedBy(), UnspscCode_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), UnspscCode_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), UnspscCode_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), UnspscCode_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
