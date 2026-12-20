package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.WorkTaskCategory;
import com.ocmms.cmms.repository.WorkTaskCategoryRepository;
import com.ocmms.cmms.service.criteria.WorkTaskCategoryCriteria;
import com.ocmms.cmms.service.dto.WorkTaskCategoryDTO;
import com.ocmms.cmms.service.mapper.WorkTaskCategoryMapper;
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
 * Service for executing complex queries for {@link WorkTaskCategory} entities in the database.
 * The main input is a {@link WorkTaskCategoryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link WorkTaskCategoryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class WorkTaskCategoryQueryService extends QueryService<WorkTaskCategory> {

    private static final Logger LOG = LoggerFactory.getLogger(WorkTaskCategoryQueryService.class);

    private final WorkTaskCategoryRepository workTaskCategoryRepository;

    private final WorkTaskCategoryMapper workTaskCategoryMapper;

    public WorkTaskCategoryQueryService(
        WorkTaskCategoryRepository workTaskCategoryRepository,
        WorkTaskCategoryMapper workTaskCategoryMapper
    ) {
        this.workTaskCategoryRepository = workTaskCategoryRepository;
        this.workTaskCategoryMapper = workTaskCategoryMapper;
    }

    /**
     * Return a {@link Page} of {@link WorkTaskCategoryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<WorkTaskCategoryDTO> findByCriteria(WorkTaskCategoryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<WorkTaskCategory> specification = createSpecification(criteria);
        return workTaskCategoryRepository.findAll(specification, page).map(workTaskCategoryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(WorkTaskCategoryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<WorkTaskCategory> specification = createSpecification(criteria);
        return workTaskCategoryRepository.count(specification);
    }

    /**
     * Function to convert {@link WorkTaskCategoryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<WorkTaskCategory> createSpecification(WorkTaskCategoryCriteria criteria) {
        Specification<WorkTaskCategory> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), WorkTaskCategory_.id),
                    buildStringSpecification(criteria.getCode(), WorkTaskCategory_.code),
                    buildStringSpecification(criteria.getDescription(), WorkTaskCategory_.description),
                    buildSpecification(criteria.getShowInDropdown(), WorkTaskCategory_.showInDropdown),
                    buildStringSpecification(criteria.getCreatedBy(), WorkTaskCategory_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), WorkTaskCategory_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), WorkTaskCategory_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), WorkTaskCategory_.lastModifiedDate),
                    buildSpecification(criteria.getWorkTaskId(), root ->
                        root.join(WorkTaskCategory_.workTasks, JoinType.LEFT).get(WorkTask_.id)
                    )
                )
            );
        }
        return specification;
    }
}
