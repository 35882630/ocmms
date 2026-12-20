package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.LanguageTranslation;
import com.ocmms.cmms.repository.LanguageTranslationRepository;
import com.ocmms.cmms.service.criteria.LanguageTranslationCriteria;
import com.ocmms.cmms.service.dto.LanguageTranslationDTO;
import com.ocmms.cmms.service.mapper.LanguageTranslationMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link LanguageTranslation} entities in the database.
 * The main input is a {@link LanguageTranslationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link LanguageTranslationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class LanguageTranslationQueryService extends QueryService<LanguageTranslation> {

    private static final Logger LOG = LoggerFactory.getLogger(LanguageTranslationQueryService.class);

    private final LanguageTranslationRepository languageTranslationRepository;

    private final LanguageTranslationMapper languageTranslationMapper;

    public LanguageTranslationQueryService(
        LanguageTranslationRepository languageTranslationRepository,
        LanguageTranslationMapper languageTranslationMapper
    ) {
        this.languageTranslationRepository = languageTranslationRepository;
        this.languageTranslationMapper = languageTranslationMapper;
    }

    /**
     * Return a {@link Page} of {@link LanguageTranslationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<LanguageTranslationDTO> findByCriteria(LanguageTranslationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<LanguageTranslation> specification = createSpecification(criteria);
        return languageTranslationRepository.findAll(specification, page).map(languageTranslationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(LanguageTranslationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<LanguageTranslation> specification = createSpecification(criteria);
        return languageTranslationRepository.count(specification);
    }

    /**
     * Function to convert {@link LanguageTranslationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<LanguageTranslation> createSpecification(LanguageTranslationCriteria criteria) {
        Specification<LanguageTranslation> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), LanguageTranslation_.id),
                    buildStringSpecification(criteria.getKet(), LanguageTranslation_.ket),
                    buildStringSpecification(criteria.getKey(), LanguageTranslation_.key),
                    buildStringSpecification(criteria.getZh(), LanguageTranslation_.zh),
                    buildStringSpecification(criteria.getEn(), LanguageTranslation_.en),
                    buildStringSpecification(criteria.getCreatedBy(), LanguageTranslation_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), LanguageTranslation_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), LanguageTranslation_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), LanguageTranslation_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
