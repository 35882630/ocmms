package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.WorkPermitPpe;
import com.ocmms.cmms.repository.WorkPermitPpeRepository;
import com.ocmms.cmms.service.criteria.WorkPermitPpeCriteria;
import com.ocmms.cmms.service.dto.WorkPermitPpeDTO;
import com.ocmms.cmms.service.mapper.WorkPermitPpeMapper;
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
 * Service for executing complex queries for {@link WorkPermitPpe} entities in the database.
 * The main input is a {@link WorkPermitPpeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link WorkPermitPpeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class WorkPermitPpeQueryService extends QueryService<WorkPermitPpe> {

    private static final Logger LOG = LoggerFactory.getLogger(WorkPermitPpeQueryService.class);

    private final WorkPermitPpeRepository workPermitPpeRepository;

    private final WorkPermitPpeMapper workPermitPpeMapper;

    public WorkPermitPpeQueryService(WorkPermitPpeRepository workPermitPpeRepository, WorkPermitPpeMapper workPermitPpeMapper) {
        this.workPermitPpeRepository = workPermitPpeRepository;
        this.workPermitPpeMapper = workPermitPpeMapper;
    }

    /**
     * Return a {@link Page} of {@link WorkPermitPpeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<WorkPermitPpeDTO> findByCriteria(WorkPermitPpeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<WorkPermitPpe> specification = createSpecification(criteria);
        return workPermitPpeRepository.findAll(specification, page).map(workPermitPpeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(WorkPermitPpeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<WorkPermitPpe> specification = createSpecification(criteria);
        return workPermitPpeRepository.count(specification);
    }

    /**
     * Function to convert {@link WorkPermitPpeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<WorkPermitPpe> createSpecification(WorkPermitPpeCriteria criteria) {
        Specification<WorkPermitPpe> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(WorkPermitPpe_.workPermit, JoinType.LEFT);
                root.fetch(WorkPermitPpe_.ppeType, JoinType.LEFT);
                root.fetch(WorkPermitPpe_.verifiedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), WorkPermitPpe_.id),
                    buildRangeSpecification(criteria.getQuantityRequired(), WorkPermitPpe_.quantityRequired),
                    buildSpecification(criteria.getVerified(), WorkPermitPpe_.verified),
                    buildStringSpecification(criteria.getVerificationNote(), WorkPermitPpe_.verificationNote),
                    buildRangeSpecification(criteria.getVerifiedAt(), WorkPermitPpe_.verifiedAt),
                    buildStringSpecification(criteria.getCreatedBy(), WorkPermitPpe_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), WorkPermitPpe_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), WorkPermitPpe_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), WorkPermitPpe_.lastModifiedDate),
                    buildSpecification(criteria.getWorkPermitId(), root ->
                        root.join(WorkPermitPpe_.workPermit, JoinType.LEFT).get(WorkPermit_.id)
                    ),
                    buildSpecification(criteria.getPpeTypeId(), root -> root.join(WorkPermitPpe_.ppeType, JoinType.LEFT).get(PpeType_.id)),
                    buildSpecification(criteria.getVerifiedById(), root ->
                        root.join(WorkPermitPpe_.verifiedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
