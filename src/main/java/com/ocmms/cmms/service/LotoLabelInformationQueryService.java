package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.LotoLabelInformation;
import com.ocmms.cmms.repository.LotoLabelInformationRepository;
import com.ocmms.cmms.service.criteria.LotoLabelInformationCriteria;
import com.ocmms.cmms.service.dto.LotoLabelInformationDTO;
import com.ocmms.cmms.service.mapper.LotoLabelInformationMapper;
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
 * Service for executing complex queries for {@link LotoLabelInformation} entities in the database.
 * The main input is a {@link LotoLabelInformationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link LotoLabelInformationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class LotoLabelInformationQueryService extends QueryService<LotoLabelInformation> {

    private static final Logger LOG = LoggerFactory.getLogger(LotoLabelInformationQueryService.class);

    private final LotoLabelInformationRepository lotoLabelInformationRepository;

    private final LotoLabelInformationMapper lotoLabelInformationMapper;

    public LotoLabelInformationQueryService(
        LotoLabelInformationRepository lotoLabelInformationRepository,
        LotoLabelInformationMapper lotoLabelInformationMapper
    ) {
        this.lotoLabelInformationRepository = lotoLabelInformationRepository;
        this.lotoLabelInformationMapper = lotoLabelInformationMapper;
    }

    /**
     * Return a {@link Page} of {@link LotoLabelInformationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<LotoLabelInformationDTO> findByCriteria(LotoLabelInformationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<LotoLabelInformation> specification = createSpecification(criteria);
        return lotoLabelInformationRepository.findAll(specification, page).map(lotoLabelInformationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(LotoLabelInformationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<LotoLabelInformation> specification = createSpecification(criteria);
        return lotoLabelInformationRepository.count(specification);
    }

    /**
     * Function to convert {@link LotoLabelInformationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<LotoLabelInformation> createSpecification(LotoLabelInformationCriteria criteria) {
        Specification<LotoLabelInformation> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(LotoLabelInformation_.developedBy, JoinType.LEFT);
                root.fetch(LotoLabelInformation_.reviewedBy, JoinType.LEFT);
                root.fetch(LotoLabelInformation_.releasedBy, JoinType.LEFT);
                root.fetch(LotoLabelInformation_.lotoGeneralInformation, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), LotoLabelInformation_.id),
                    buildStringSpecification(criteria.getBarContent(), LotoLabelInformation_.barContent),
                    buildStringSpecification(criteria.getLotoTag(), LotoLabelInformation_.lotoTag),
                    buildRangeSpecification(criteria.getNextReviewDate(), LotoLabelInformation_.nextReviewDate),
                    buildStringSpecification(criteria.getNote(), LotoLabelInformation_.note),
                    buildStringSpecification(criteria.getDeviceDescription(), LotoLabelInformation_.deviceDescription),
                    buildStringSpecification(criteria.getLocation(), LotoLabelInformation_.location),
                    buildStringSpecification(criteria.getMemo(), LotoLabelInformation_.memo),
                    buildSpecification(criteria.getStatus(), LotoLabelInformation_.status),
                    buildRangeSpecification(criteria.getDevelopedDate(), LotoLabelInformation_.developedDate),
                    buildRangeSpecification(criteria.getReviewedDate(), LotoLabelInformation_.reviewedDate),
                    buildStringSpecification(criteria.getProcessComment(), LotoLabelInformation_.processComment),
                    buildRangeSpecification(criteria.getReleasedDate(), LotoLabelInformation_.releasedDate),
                    buildRangeSpecification(criteria.getVersion(), LotoLabelInformation_.version),
                    buildStringSpecification(criteria.getCreatedBy(), LotoLabelInformation_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), LotoLabelInformation_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), LotoLabelInformation_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), LotoLabelInformation_.lastModifiedDate),
                    buildSpecification(criteria.getDevelopedById(), root ->
                        root.join(LotoLabelInformation_.developedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getReviewedById(), root ->
                        root.join(LotoLabelInformation_.reviewedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getReleasedById(), root ->
                        root.join(LotoLabelInformation_.releasedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getLotoGeneralInformationId(), root ->
                        root.join(LotoLabelInformation_.lotoGeneralInformation, JoinType.LEFT).get(LotoGeneralInformation_.id)
                    ),
                    buildSpecification(criteria.getLotoHazardousPointId(), root ->
                        root.join(LotoLabelInformation_.lotoHazardousPoints, JoinType.LEFT).get(LotoHazardousPoint_.id)
                    )
                )
            );
        }
        return specification;
    }
}
