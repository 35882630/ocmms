package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MaterialOutstock;
import com.ocmms.cmms.repository.MaterialOutstockRepository;
import com.ocmms.cmms.service.criteria.MaterialOutstockCriteria;
import com.ocmms.cmms.service.dto.MaterialOutstockDTO;
import com.ocmms.cmms.service.mapper.MaterialOutstockMapper;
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
 * Service for executing complex queries for {@link MaterialOutstock} entities in the database.
 * The main input is a {@link MaterialOutstockCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MaterialOutstockDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MaterialOutstockQueryService extends QueryService<MaterialOutstock> {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialOutstockQueryService.class);

    private final MaterialOutstockRepository materialOutstockRepository;

    private final MaterialOutstockMapper materialOutstockMapper;

    public MaterialOutstockQueryService(
        MaterialOutstockRepository materialOutstockRepository,
        MaterialOutstockMapper materialOutstockMapper
    ) {
        this.materialOutstockRepository = materialOutstockRepository;
        this.materialOutstockMapper = materialOutstockMapper;
    }

    /**
     * Return a {@link Page} of {@link MaterialOutstockDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MaterialOutstockDTO> findByCriteria(MaterialOutstockCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MaterialOutstock> specification = createSpecification(criteria);
        return materialOutstockRepository.findAll(specification, page).map(materialOutstockMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MaterialOutstockCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MaterialOutstock> specification = createSpecification(criteria);
        return materialOutstockRepository.count(specification);
    }

    /**
     * Function to convert {@link MaterialOutstockCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MaterialOutstock> createSpecification(MaterialOutstockCriteria criteria) {
        Specification<MaterialOutstock> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(MaterialOutstock_.receiver, JoinType.LEFT);
                root.fetch(MaterialOutstock_.keeper, JoinType.LEFT);
                root.fetch(MaterialOutstock_.workTask, JoinType.LEFT);
                root.fetch(MaterialOutstock_.materialInstock, JoinType.LEFT);
                root.fetch(MaterialOutstock_.materialInventory, JoinType.LEFT);
                root.fetch(MaterialOutstock_.procurementInformation, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MaterialOutstock_.id),
                    buildRangeSpecification(criteria.getOutstockDate(), MaterialOutstock_.outstockDate),
                    buildRangeSpecification(criteria.getQuantity(), MaterialOutstock_.quantity),
                    buildStringSpecification(criteria.getMemo(), MaterialOutstock_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), MaterialOutstock_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), MaterialOutstock_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), MaterialOutstock_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), MaterialOutstock_.lastModifiedDate),
                    buildSpecification(criteria.getReceiverId(), root ->
                        root.join(MaterialOutstock_.receiver, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getKeeperId(), root ->
                        root.join(MaterialOutstock_.keeper, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getWorkTaskId(), root ->
                        root.join(MaterialOutstock_.workTask, JoinType.LEFT).get(WorkTask_.id)
                    ),
                    buildSpecification(criteria.getMaterialInstockId(), root ->
                        root.join(MaterialOutstock_.materialInstock, JoinType.LEFT).get(MaterialInstock_.id)
                    ),
                    buildSpecification(criteria.getMaterialInventoryId(), root ->
                        root.join(MaterialOutstock_.materialInventory, JoinType.LEFT).get(MaterialInventory_.id)
                    ),
                    buildSpecification(criteria.getProcurementInformationId(), root ->
                        root.join(MaterialOutstock_.procurementInformation, JoinType.LEFT).get(ProcurementInformation_.id)
                    )
                )
            );
        }
        return specification;
    }
}
