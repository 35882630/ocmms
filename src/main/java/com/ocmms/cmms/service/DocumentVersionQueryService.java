package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.DocumentVersion;
import com.ocmms.cmms.repository.DocumentVersionRepository;
import com.ocmms.cmms.service.criteria.DocumentVersionCriteria;
import com.ocmms.cmms.service.dto.DocumentVersionDTO;
import com.ocmms.cmms.service.mapper.DocumentVersionMapper;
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
 * Service for executing complex queries for {@link DocumentVersion} entities in the database.
 * The main input is a {@link DocumentVersionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DocumentVersionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DocumentVersionQueryService extends QueryService<DocumentVersion> {

    private static final Logger LOG = LoggerFactory.getLogger(DocumentVersionQueryService.class);

    private final DocumentVersionRepository documentVersionRepository;

    private final DocumentVersionMapper documentVersionMapper;

    public DocumentVersionQueryService(DocumentVersionRepository documentVersionRepository, DocumentVersionMapper documentVersionMapper) {
        this.documentVersionRepository = documentVersionRepository;
        this.documentVersionMapper = documentVersionMapper;
    }

    /**
     * Return a {@link Page} of {@link DocumentVersionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DocumentVersionDTO> findByCriteria(DocumentVersionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DocumentVersion> specification = createSpecification(criteria);
        return documentVersionRepository.findAll(specification, page).map(documentVersionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DocumentVersionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DocumentVersion> specification = createSpecification(criteria);
        return documentVersionRepository.count(specification);
    }

    /**
     * Function to convert {@link DocumentVersionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DocumentVersion> createSpecification(DocumentVersionCriteria criteria) {
        Specification<DocumentVersion> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(DocumentVersion_.document, JoinType.LEFT);
                root.fetch(DocumentVersion_.uploadedBy, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), DocumentVersion_.id),
                    buildRangeSpecification(criteria.getVersionNumber(), DocumentVersion_.versionNumber),
                    buildStringSpecification(criteria.getVersionLabel(), DocumentVersion_.versionLabel),
                    buildSpecification(criteria.getChangeType(), DocumentVersion_.changeType),
                    buildRangeSpecification(criteria.getPreviousVersionNumber(), DocumentVersion_.previousVersionNumber),
                    buildStringSpecification(criteria.getOriginalFileName(), DocumentVersion_.originalFileName),
                    buildStringSpecification(criteria.getStorageKey(), DocumentVersion_.storageKey),
                    buildStringSpecification(criteria.getContentType(), DocumentVersion_.contentType),
                    buildRangeSpecification(criteria.getSizeBytes(), DocumentVersion_.sizeBytes),
                    buildStringSpecification(criteria.getSha256(), DocumentVersion_.sha256),
                    buildStringSpecification(criteria.getChangeSummary(), DocumentVersion_.changeSummary),
                    buildRangeSpecification(criteria.getCreatedAt(), DocumentVersion_.createdAt),
                    buildStringSpecification(criteria.getCreatedBy(), DocumentVersion_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), DocumentVersion_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), DocumentVersion_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), DocumentVersion_.lastModifiedDate),
                    buildSpecification(criteria.getDocumentId(), root ->
                        root.join(DocumentVersion_.document, JoinType.LEFT).get(Document_.id)
                    ),
                    buildSpecification(criteria.getUploadedById(), root ->
                        root.join(DocumentVersion_.uploadedBy, JoinType.LEFT).get(OrganizationMember_.id)
                    )
                )
            );
        }
        return specification;
    }
}
