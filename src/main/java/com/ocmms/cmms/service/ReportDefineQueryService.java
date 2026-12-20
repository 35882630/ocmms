package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ReportDefine;
import com.ocmms.cmms.repository.ReportDefineRepository;
import com.ocmms.cmms.service.criteria.ReportDefineCriteria;
import com.ocmms.cmms.service.dto.ReportDefineDTO;
import com.ocmms.cmms.service.mapper.ReportDefineMapper;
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
 * Service for executing complex queries for {@link ReportDefine} entities in the database.
 * The main input is a {@link ReportDefineCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ReportDefineDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ReportDefineQueryService extends QueryService<ReportDefine> {

    private static final Logger LOG = LoggerFactory.getLogger(ReportDefineQueryService.class);

    private final ReportDefineRepository reportDefineRepository;

    private final ReportDefineMapper reportDefineMapper;

    public ReportDefineQueryService(ReportDefineRepository reportDefineRepository, ReportDefineMapper reportDefineMapper) {
        this.reportDefineRepository = reportDefineRepository;
        this.reportDefineMapper = reportDefineMapper;
    }

    /**
     * Return a {@link Page} of {@link ReportDefineDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ReportDefineDTO> findByCriteria(ReportDefineCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ReportDefine> specification = createSpecification(criteria);
        return reportDefineRepository.findAll(specification, page).map(reportDefineMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ReportDefineCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ReportDefine> specification = createSpecification(criteria);
        return reportDefineRepository.count(specification);
    }

    /**
     * Function to convert {@link ReportDefineCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ReportDefine> createSpecification(ReportDefineCriteria criteria) {
        Specification<ReportDefine> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ReportDefine_.id),
                    buildStringSpecification(criteria.getName(), ReportDefine_.name),
                    buildStringSpecification(criteria.getParameters(), ReportDefine_.parameters),
                    buildStringSpecification(criteria.getTitle(), ReportDefine_.title),
                    buildStringSpecification(criteria.getEntityName(), ReportDefine_.entityName),
                    buildStringSpecification(criteria.getCreatedBy(), ReportDefine_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ReportDefine_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ReportDefine_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ReportDefine_.lastModifiedDate),
                    buildSpecification(criteria.getReportTemplateId(), root ->
                        root.join(ReportDefine_.reportTemplates, JoinType.LEFT).get(ReportTemplate_.id)
                    )
                )
            );
        }
        return specification;
    }
}
