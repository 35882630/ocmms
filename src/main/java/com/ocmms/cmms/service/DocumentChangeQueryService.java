package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.DocumentChange;
import com.ocmms.cmms.repository.DocumentChangeRepository;
import com.ocmms.cmms.service.criteria.DocumentChangeCriteria;
import com.ocmms.cmms.service.dto.DocumentChangeDTO;
import com.ocmms.cmms.service.mapper.DocumentChangeMapper;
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
 * Service for executing complex queries for {@link DocumentChange} entities in the database.
 * The main input is a {@link DocumentChangeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DocumentChangeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DocumentChangeQueryService extends QueryService<DocumentChange> {

    private static final Logger LOG = LoggerFactory.getLogger(DocumentChangeQueryService.class);

    private final DocumentChangeRepository documentChangeRepository;

    private final DocumentChangeMapper documentChangeMapper;

    public DocumentChangeQueryService(DocumentChangeRepository documentChangeRepository, DocumentChangeMapper documentChangeMapper) {
        this.documentChangeRepository = documentChangeRepository;
        this.documentChangeMapper = documentChangeMapper;
    }

    /**
     * Return a {@link Page} of {@link DocumentChangeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DocumentChangeDTO> findByCriteria(DocumentChangeCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DocumentChange> specification = createSpecification(criteria);
        return documentChangeRepository.findAll(specification, page).map(documentChangeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DocumentChangeCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DocumentChange> specification = createSpecification(criteria);
        return documentChangeRepository.count(specification);
    }

    /**
     * Function to convert {@link DocumentChangeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DocumentChange> createSpecification(DocumentChangeCriteria criteria) {
        Specification<DocumentChange> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(DocumentChange_.document, JoinType.LEFT);
                root.fetch(DocumentChange_.documentVersion, JoinType.LEFT);
                root.fetch(DocumentChange_.changedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), DocumentChange_.id),
                    buildSpecification(criteria.getChangeType(), DocumentChange_.changeType),
                    buildRangeSpecification(criteria.getChangedAt(), DocumentChange_.changedAt),
                    buildStringSpecification(criteria.getSummary(), DocumentChange_.summary),
                    buildStringSpecification(criteria.getChangedFields(), DocumentChange_.changedFields),
                    buildStringSpecification(criteria.getPreviousTitle(), DocumentChange_.previousTitle),
                    buildStringSpecification(criteria.getCurrentTitle(), DocumentChange_.currentTitle),
                    buildStringSpecification(criteria.getPreviousParentCode(), DocumentChange_.previousParentCode),
                    buildStringSpecification(criteria.getCurrentParentCode(), DocumentChange_.currentParentCode),
                    buildRangeSpecification(criteria.getPreviousVersionNumber(), DocumentChange_.previousVersionNumber),
                    buildRangeSpecification(criteria.getCurrentVersionNumber(), DocumentChange_.currentVersionNumber),
                    buildStringSpecification(criteria.getPreviousContentHash(), DocumentChange_.previousContentHash),
                    buildStringSpecification(criteria.getCurrentContentHash(), DocumentChange_.currentContentHash),
                    buildStringSpecification(criteria.getCreatedBy(), DocumentChange_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), DocumentChange_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), DocumentChange_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), DocumentChange_.lastModifiedDate),
                    buildSpecification(criteria.getDocumentId(), root ->
                        root.join(DocumentChange_.document, JoinType.LEFT).get(Document_.id)
                    ),
                    buildSpecification(criteria.getDocumentVersionId(), root ->
                        root.join(DocumentChange_.documentVersion, JoinType.LEFT).get(DocumentVersion_.id)
                    ),
                    buildSpecification(criteria.getChangedById(), root ->
                        root.join(DocumentChange_.changedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
