package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.RewardRecognition;
import com.ocmms.cmms.repository.RewardRecognitionRepository;
import com.ocmms.cmms.service.criteria.RewardRecognitionCriteria;
import com.ocmms.cmms.service.dto.RewardRecognitionDTO;
import com.ocmms.cmms.service.mapper.RewardRecognitionMapper;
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
 * Service for executing complex queries for {@link RewardRecognition} entities in the database.
 * The main input is a {@link RewardRecognitionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link RewardRecognitionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RewardRecognitionQueryService extends QueryService<RewardRecognition> {

    private static final Logger LOG = LoggerFactory.getLogger(RewardRecognitionQueryService.class);

    private final RewardRecognitionRepository rewardRecognitionRepository;

    private final RewardRecognitionMapper rewardRecognitionMapper;

    public RewardRecognitionQueryService(
        RewardRecognitionRepository rewardRecognitionRepository,
        RewardRecognitionMapper rewardRecognitionMapper
    ) {
        this.rewardRecognitionRepository = rewardRecognitionRepository;
        this.rewardRecognitionMapper = rewardRecognitionMapper;
    }

    /**
     * Return a {@link Page} of {@link RewardRecognitionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RewardRecognitionDTO> findByCriteria(RewardRecognitionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RewardRecognition> specification = createSpecification(criteria);
        return rewardRecognitionRepository.findAll(specification, page).map(rewardRecognitionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RewardRecognitionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<RewardRecognition> specification = createSpecification(criteria);
        return rewardRecognitionRepository.count(specification);
    }

    /**
     * Function to convert {@link RewardRecognitionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RewardRecognition> createSpecification(RewardRecognitionCriteria criteria) {
        Specification<RewardRecognition> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(RewardRecognition_.member, JoinType.LEFT);
                root.fetch(RewardRecognition_.release, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), RewardRecognition_.id),
                    buildStringSpecification(criteria.getDescription(), RewardRecognition_.description),
                    buildStringSpecification(criteria.getDepartment(), RewardRecognition_.department),
                    buildStringSpecification(criteria.getAvatar(), RewardRecognition_.avatar),
                    buildSpecification(criteria.getEnabled(), RewardRecognition_.enabled),
                    buildStringSpecification(criteria.getMemo(), RewardRecognition_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), RewardRecognition_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), RewardRecognition_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), RewardRecognition_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), RewardRecognition_.lastModifiedDate),
                    buildSpecification(criteria.getMemberId(), root ->
                        root.join(RewardRecognition_.member, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getReleaseId(), root ->
                        root.join(RewardRecognition_.release, JoinType.LEFT).get(Organization_.id)
                    )
                )
            );
        }
        return specification;
    }
}
