package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MaterialInstock;
import com.ocmms.cmms.repository.MaterialInstockRepository;
import com.ocmms.cmms.service.criteria.MaterialInstockCriteria;
import com.ocmms.cmms.service.dto.MaterialInstockDTO;
import com.ocmms.cmms.service.mapper.MaterialInstockMapper;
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
 * Service for executing complex queries for {@link MaterialInstock} entities in the database.
 * The main input is a {@link MaterialInstockCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MaterialInstockDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MaterialInstockQueryService extends QueryService<MaterialInstock> {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInstockQueryService.class);

    private final MaterialInstockRepository materialInstockRepository;

    private final MaterialInstockMapper materialInstockMapper;

    public MaterialInstockQueryService(MaterialInstockRepository materialInstockRepository, MaterialInstockMapper materialInstockMapper) {
        this.materialInstockRepository = materialInstockRepository;
        this.materialInstockMapper = materialInstockMapper;
    }

    /**
     * Return a {@link Page} of {@link MaterialInstockDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MaterialInstockDTO> findByCriteria(MaterialInstockCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MaterialInstock> specification = createSpecification(criteria);
        return materialInstockRepository.findAll(specification, page).map(materialInstockMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MaterialInstockCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MaterialInstock> specification = createSpecification(criteria);
        return materialInstockRepository.count(specification);
    }

    /**
     * Function to convert {@link MaterialInstockCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MaterialInstock> createSpecification(MaterialInstockCriteria criteria) {
        Specification<MaterialInstock> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(MaterialInstock_.receiver, JoinType.LEFT);
                root.fetch(MaterialInstock_.procurementInformation, JoinType.LEFT);
                root.fetch(MaterialInstock_.materialInventory, JoinType.LEFT);
                root.fetch(MaterialInstock_.stockLocation, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MaterialInstock_.id),
                    buildRangeSpecification(criteria.getExpirationDate(), MaterialInstock_.expirationDate),
                    buildRangeSpecification(criteria.getInstockDate(), MaterialInstock_.instockDate),
                    buildRangeSpecification(criteria.getQuantity(), MaterialInstock_.quantity),
                    buildRangeSpecification(criteria.getUnitPrice(), MaterialInstock_.unitPrice),
                    buildStringSpecification(criteria.getCreatedBy(), MaterialInstock_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), MaterialInstock_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), MaterialInstock_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), MaterialInstock_.lastModifiedDate),
                    buildSpecification(criteria.getReceiverId(), root ->
                        root.join(MaterialInstock_.receiver, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getProcurementInformationId(), root ->
                        root.join(MaterialInstock_.procurementInformation, JoinType.LEFT).get(ProcurementInformation_.id)
                    ),
                    buildSpecification(criteria.getMaterialInventoryId(), root ->
                        root.join(MaterialInstock_.materialInventory, JoinType.LEFT).get(MaterialInventory_.id)
                    ),
                    buildSpecification(criteria.getStockLocationId(), root ->
                        root.join(MaterialInstock_.stockLocation, JoinType.LEFT).get(StockLocation_.id)
                    )
                )
            );
        }
        return specification;
    }
}
