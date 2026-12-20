package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.LotoGeneralInformation;
import com.ocmms.cmms.repository.LotoGeneralInformationRepository;
import com.ocmms.cmms.service.criteria.LotoGeneralInformationCriteria;
import com.ocmms.cmms.service.dto.LotoGeneralInformationDTO;
import com.ocmms.cmms.service.mapper.LotoGeneralInformationMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link LotoGeneralInformation} entities in the database.
 * The main input is a {@link LotoGeneralInformationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link LotoGeneralInformationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class LotoGeneralInformationQueryService extends QueryService<LotoGeneralInformation> {

    private static final Logger LOG = LoggerFactory.getLogger(LotoGeneralInformationQueryService.class);

    private final LotoGeneralInformationRepository lotoGeneralInformationRepository;

    private final LotoGeneralInformationMapper lotoGeneralInformationMapper;

    public LotoGeneralInformationQueryService(
        LotoGeneralInformationRepository lotoGeneralInformationRepository,
        LotoGeneralInformationMapper lotoGeneralInformationMapper
    ) {
        this.lotoGeneralInformationRepository = lotoGeneralInformationRepository;
        this.lotoGeneralInformationMapper = lotoGeneralInformationMapper;
    }

    /**
     * Return a {@link Page} of {@link LotoGeneralInformationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<LotoGeneralInformationDTO> findByCriteria(LotoGeneralInformationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<LotoGeneralInformation> specification = createSpecification(criteria);
        return lotoGeneralInformationRepository.findAll(specification, page).map(lotoGeneralInformationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(LotoGeneralInformationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<LotoGeneralInformation> specification = createSpecification(criteria);
        return lotoGeneralInformationRepository.count(specification);
    }

    /**
     * Function to convert {@link LotoGeneralInformationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<LotoGeneralInformation> createSpecification(LotoGeneralInformationCriteria criteria) {
        Specification<LotoGeneralInformation> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), LotoGeneralInformation_.id),
                    buildStringSpecification(criteria.getLogoUrl(), LotoGeneralInformation_.logoUrl),
                    buildStringSpecification(criteria.getPreparation(), LotoGeneralInformation_.preparation),
                    buildStringSpecification(criteria.getRestorationEnergySource(), LotoGeneralInformation_.restorationEnergySource),
                    buildStringSpecification(criteria.getSafetyReminder(), LotoGeneralInformation_.safetyReminder),
                    buildStringSpecification(criteria.getShutdown(), LotoGeneralInformation_.shutdown),
                    buildStringSpecification(criteria.getTitle(), LotoGeneralInformation_.title),
                    buildStringSpecification(criteria.getExecution(), LotoGeneralInformation_.execution),
                    buildStringSpecification(criteria.getPointReminder(), LotoGeneralInformation_.pointReminder),
                    buildStringSpecification(criteria.getCreatedBy(), LotoGeneralInformation_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), LotoGeneralInformation_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), LotoGeneralInformation_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), LotoGeneralInformation_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
