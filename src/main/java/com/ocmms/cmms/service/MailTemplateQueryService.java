package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MailTemplate;
import com.ocmms.cmms.repository.MailTemplateRepository;
import com.ocmms.cmms.service.criteria.MailTemplateCriteria;
import com.ocmms.cmms.service.dto.MailTemplateDTO;
import com.ocmms.cmms.service.mapper.MailTemplateMapper;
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
 * Service for executing complex queries for {@link MailTemplate} entities in the database.
 * The main input is a {@link MailTemplateCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MailTemplateDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MailTemplateQueryService extends QueryService<MailTemplate> {

    private static final Logger LOG = LoggerFactory.getLogger(MailTemplateQueryService.class);

    private final MailTemplateRepository mailTemplateRepository;

    private final MailTemplateMapper mailTemplateMapper;

    public MailTemplateQueryService(MailTemplateRepository mailTemplateRepository, MailTemplateMapper mailTemplateMapper) {
        this.mailTemplateRepository = mailTemplateRepository;
        this.mailTemplateMapper = mailTemplateMapper;
    }

    /**
     * Return a {@link Page} of {@link MailTemplateDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MailTemplateDTO> findByCriteria(MailTemplateCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MailTemplate> specification = createSpecification(criteria);
        return mailTemplateRepository.findAll(specification, page).map(mailTemplateMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MailTemplateCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MailTemplate> specification = createSpecification(criteria);
        return mailTemplateRepository.count(specification);
    }

    /**
     * Function to convert {@link MailTemplateCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MailTemplate> createSpecification(MailTemplateCriteria criteria) {
        Specification<MailTemplate> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MailTemplate_.id),
                    buildStringSpecification(criteria.getContent(), MailTemplate_.content),
                    buildStringSpecification(criteria.getTitle(), MailTemplate_.title),
                    buildStringSpecification(criteria.getTemplate(), MailTemplate_.template),
                    buildStringSpecification(criteria.getName(), MailTemplate_.name),
                    buildStringSpecification(criteria.getRecepientAddress(), MailTemplate_.recepientAddress),
                    buildStringSpecification(criteria.getCopyAddress(), MailTemplate_.copyAddress),
                    buildStringSpecification(criteria.getCreatedBy(), MailTemplate_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), MailTemplate_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), MailTemplate_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), MailTemplate_.lastModifiedDate),
                    buildSpecification(criteria.getReportTemplateId(), root ->
                        root.join(MailTemplate_.reportTemplates, JoinType.LEFT).get(ReportTemplate_.id)
                    )
                )
            );
        }
        return specification;
    }
}
