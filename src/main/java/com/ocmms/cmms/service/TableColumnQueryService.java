package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.TableColumn;
import com.ocmms.cmms.repository.TableColumnRepository;
import com.ocmms.cmms.service.criteria.TableColumnCriteria;
import com.ocmms.cmms.service.dto.TableColumnDTO;
import com.ocmms.cmms.service.mapper.TableColumnMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link TableColumn} entities in the database.
 * The main input is a {@link TableColumnCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link TableColumnDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TableColumnQueryService extends QueryService<TableColumn> {

    private static final Logger LOG = LoggerFactory.getLogger(TableColumnQueryService.class);

    private final TableColumnRepository tableColumnRepository;

    private final TableColumnMapper tableColumnMapper;

    public TableColumnQueryService(TableColumnRepository tableColumnRepository, TableColumnMapper tableColumnMapper) {
        this.tableColumnRepository = tableColumnRepository;
        this.tableColumnMapper = tableColumnMapper;
    }

    /**
     * Return a {@link Page} of {@link TableColumnDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<TableColumnDTO> findByCriteria(TableColumnCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<TableColumn> specification = createSpecification(criteria);
        return tableColumnRepository.findAll(specification, page).map(tableColumnMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TableColumnCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<TableColumn> specification = createSpecification(criteria);
        return tableColumnRepository.count(specification);
    }

    /**
     * Function to convert {@link TableColumnCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<TableColumn> createSpecification(TableColumnCriteria criteria) {
        Specification<TableColumn> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), TableColumn_.id),
                    buildStringSpecification(criteria.getEntityRoute(), TableColumn_.entityRoute),
                    buildStringSpecification(criteria.getTableName(), TableColumn_.tableName),
                    buildStringSpecification(criteria.getFieldName(), TableColumn_.fieldName),
                    buildStringSpecification(criteria.getDisplayField(), TableColumn_.displayField),
                    buildStringSpecification(criteria.getSortField(), TableColumn_.sortField),
                    buildStringSpecification(criteria.getLabelKey(), TableColumn_.labelKey),
                    buildSpecification(criteria.getSortable(), TableColumn_.sortable),
                    buildSpecification(criteria.getDefaultVisible(), TableColumn_.defaultVisible),
                    buildRangeSpecification(criteria.getWidth(), TableColumn_.width),
                    buildRangeSpecification(criteria.getDisplayOrder(), TableColumn_.displayOrder),
                    buildStringSpecification(criteria.getCreatedBy(), TableColumn_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), TableColumn_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), TableColumn_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), TableColumn_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
