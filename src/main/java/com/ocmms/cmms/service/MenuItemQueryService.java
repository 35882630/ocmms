package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MenuItem;
import com.ocmms.cmms.repository.MenuItemRepository;
import com.ocmms.cmms.service.criteria.MenuItemCriteria;
import com.ocmms.cmms.service.dto.MenuItemDTO;
import com.ocmms.cmms.service.mapper.MenuItemMapper;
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
 * Service for executing complex queries for {@link MenuItem} entities in the database.
 * The main input is a {@link MenuItemCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MenuItemDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MenuItemQueryService extends QueryService<MenuItem> {

    private static final Logger LOG = LoggerFactory.getLogger(MenuItemQueryService.class);

    private final MenuItemRepository menuItemRepository;

    private final MenuItemMapper menuItemMapper;

    public MenuItemQueryService(MenuItemRepository menuItemRepository, MenuItemMapper menuItemMapper) {
        this.menuItemRepository = menuItemRepository;
        this.menuItemMapper = menuItemMapper;
    }

    /**
     * Return a {@link Page} of {@link MenuItemDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MenuItemDTO> findByCriteria(MenuItemCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MenuItem> specification = createSpecification(criteria);
        return menuItemRepository.findAll(specification, page).map(menuItemMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MenuItemCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MenuItem> specification = createSpecification(criteria);
        return menuItemRepository.count(specification);
    }

    /**
     * Function to convert {@link MenuItemCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MenuItem> createSpecification(MenuItemCriteria criteria) {
        Specification<MenuItem> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(MenuItem_.menuItem, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MenuItem_.id),
                    buildStringSpecification(criteria.getPath(), MenuItem_.path),
                    buildStringSpecification(criteria.getLabelKey(), MenuItem_.labelKey),
                    buildStringSpecification(criteria.getAuthorities(), MenuItem_.authorities),
                    buildRangeSpecification(criteria.getDisplayOrder(), MenuItem_.displayOrder),
                    buildSpecification(criteria.getNewWindow(), MenuItem_.newWindow),
                    buildSpecification(criteria.getActive(), MenuItem_.active),
                    buildStringSpecification(criteria.getCode(), MenuItem_.code),
                    buildStringSpecification(criteria.getCreatedBy(), MenuItem_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), MenuItem_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), MenuItem_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), MenuItem_.lastModifiedDate),
                    buildSpecification(criteria.getMenuItemId(), root -> root.join(MenuItem_.menuItem, JoinType.LEFT).get(MenuItem_.id)),
                    buildSpecification(criteria.getMenuItemsId(), root -> root.join(MenuItem_.menuItemses, JoinType.LEFT).get(MenuItem_.id))
                )
            );
        }
        return specification;
    }
}
