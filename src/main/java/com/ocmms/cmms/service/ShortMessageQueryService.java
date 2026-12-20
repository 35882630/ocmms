package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ShortMessage;
import com.ocmms.cmms.repository.ShortMessageRepository;
import com.ocmms.cmms.service.criteria.ShortMessageCriteria;
import com.ocmms.cmms.service.dto.ShortMessageDTO;
import com.ocmms.cmms.service.mapper.ShortMessageMapper;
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
 * Service for executing complex queries for {@link ShortMessage} entities in the database.
 * The main input is a {@link ShortMessageCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ShortMessageDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ShortMessageQueryService extends QueryService<ShortMessage> {

    private static final Logger LOG = LoggerFactory.getLogger(ShortMessageQueryService.class);

    private final ShortMessageRepository shortMessageRepository;

    private final ShortMessageMapper shortMessageMapper;

    public ShortMessageQueryService(ShortMessageRepository shortMessageRepository, ShortMessageMapper shortMessageMapper) {
        this.shortMessageRepository = shortMessageRepository;
        this.shortMessageMapper = shortMessageMapper;
    }

    /**
     * Return a {@link Page} of {@link ShortMessageDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ShortMessageDTO> findByCriteria(ShortMessageCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ShortMessage> specification = createSpecification(criteria);
        return shortMessageRepository.findAll(specification, page).map(shortMessageMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ShortMessageCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ShortMessage> specification = createSpecification(criteria);
        return shortMessageRepository.count(specification);
    }

    /**
     * Function to convert {@link ShortMessageCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ShortMessage> createSpecification(ShortMessageCriteria criteria) {
        Specification<ShortMessage> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ShortMessage_.submitter, JoinType.LEFT);
                root.fetch(ShortMessage_.approver, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ShortMessage_.id),
                    buildStringSpecification(criteria.getMessage(), ShortMessage_.message),
                    buildSpecification(criteria.getMessageType(), ShortMessage_.messageType),
                    buildSpecification(criteria.getEnabled(), ShortMessage_.enabled),
                    buildRangeSpecification(criteria.getStartDay(), ShortMessage_.startDay),
                    buildRangeSpecification(criteria.getEndDate(), ShortMessage_.endDate),
                    buildStringSpecification(criteria.getMemo(), ShortMessage_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), ShortMessage_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ShortMessage_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ShortMessage_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ShortMessage_.lastModifiedDate),
                    buildSpecification(criteria.getSubmitterId(), root ->
                        root.join(ShortMessage_.submitter, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getApproverId(), root ->
                        root.join(ShortMessage_.approver, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
