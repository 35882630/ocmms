package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.AccessControlDoor;
import com.ocmms.cmms.repository.AccessControlDoorRepository;
import com.ocmms.cmms.service.criteria.AccessControlDoorCriteria;
import com.ocmms.cmms.service.dto.AccessControlDoorDTO;
import com.ocmms.cmms.service.mapper.AccessControlDoorMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link AccessControlDoor} entities in the database.
 * The main input is a {@link AccessControlDoorCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AccessControlDoorDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AccessControlDoorQueryService extends QueryService<AccessControlDoor> {

    private static final Logger LOG = LoggerFactory.getLogger(AccessControlDoorQueryService.class);

    private final AccessControlDoorRepository accessControlDoorRepository;

    private final AccessControlDoorMapper accessControlDoorMapper;

    public AccessControlDoorQueryService(
        AccessControlDoorRepository accessControlDoorRepository,
        AccessControlDoorMapper accessControlDoorMapper
    ) {
        this.accessControlDoorRepository = accessControlDoorRepository;
        this.accessControlDoorMapper = accessControlDoorMapper;
    }

    /**
     * Return a {@link Page} of {@link AccessControlDoorDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AccessControlDoorDTO> findByCriteria(AccessControlDoorCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AccessControlDoor> specification = createSpecification(criteria);
        return accessControlDoorRepository.findAll(specification, page).map(accessControlDoorMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AccessControlDoorCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<AccessControlDoor> specification = createSpecification(criteria);
        return accessControlDoorRepository.count(specification);
    }

    /**
     * Function to convert {@link AccessControlDoorCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AccessControlDoor> createSpecification(AccessControlDoorCriteria criteria) {
        Specification<AccessControlDoor> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), AccessControlDoor_.id),
                    buildStringSpecification(criteria.getDoorIndexCode(), AccessControlDoor_.doorIndexCode),
                    buildStringSpecification(criteria.getDoorName(), AccessControlDoor_.doorName),
                    buildStringSpecification(criteria.getMemo(), AccessControlDoor_.memo),
                    buildStringSpecification(criteria.getDescription(), AccessControlDoor_.description),
                    buildSpecification(criteria.getFunctionType(), AccessControlDoor_.functionType),
                    buildStringSpecification(criteria.getInAndOutType(), AccessControlDoor_.inAndOutType),
                    buildStringSpecification(criteria.getCreatedBy(), AccessControlDoor_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), AccessControlDoor_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), AccessControlDoor_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), AccessControlDoor_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
