package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.repository.ProcurementInformationRepository;
import com.ocmms.cmms.service.criteria.ProcurementInformationCriteria;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import com.ocmms.cmms.service.mapper.ProcurementInformationMapper;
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
 * Service for executing complex queries for {@link ProcurementInformation} entities in the database.
 * The main input is a {@link ProcurementInformationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProcurementInformationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProcurementInformationQueryService extends QueryService<ProcurementInformation> {

    private static final Logger LOG = LoggerFactory.getLogger(ProcurementInformationQueryService.class);

    private final ProcurementInformationRepository procurementInformationRepository;

    private final ProcurementInformationMapper procurementInformationMapper;

    public ProcurementInformationQueryService(
        ProcurementInformationRepository procurementInformationRepository,
        ProcurementInformationMapper procurementInformationMapper
    ) {
        this.procurementInformationRepository = procurementInformationRepository;
        this.procurementInformationMapper = procurementInformationMapper;
    }

    /**
     * Return a {@link Page} of {@link ProcurementInformationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProcurementInformationDTO> findByCriteria(ProcurementInformationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProcurementInformation> specification = createSpecification(criteria);
        return procurementInformationRepository.findAll(specification, page).map(procurementInformationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProcurementInformationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProcurementInformation> specification = createSpecification(criteria);
        return procurementInformationRepository.count(specification);
    }

    /**
     * Function to convert {@link ProcurementInformationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProcurementInformation> createSpecification(ProcurementInformationCriteria criteria) {
        Specification<ProcurementInformation> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProcurementInformation_.requester, JoinType.LEFT);
                root.fetch(ProcurementInformation_.materialInventory, JoinType.LEFT);
                root.fetch(ProcurementInformation_.currency, JoinType.LEFT);
                root.fetch(ProcurementInformation_.purchaseRequestPriority, JoinType.LEFT);
                root.fetch(ProcurementInformation_.purchaseRequestCategory, JoinType.LEFT);
                root.fetch(ProcurementInformation_.supplier, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProcurementInformation_.id),
                    buildRangeSpecification(criteria.getRequisitionDate(), ProcurementInformation_.requisitionDate),
                    buildStringSpecification(criteria.getRequisition(), ProcurementInformation_.requisition),
                    buildRangeSpecification(criteria.getPurchaseOrderDate(), ProcurementInformation_.purchaseOrderDate),
                    buildStringSpecification(criteria.getPurchaseOrder(), ProcurementInformation_.purchaseOrder),
                    buildRangeSpecification(criteria.getQuantity(), ProcurementInformation_.quantity),
                    buildRangeSpecification(criteria.getInstocked(), ProcurementInformation_.instocked),
                    buildRangeSpecification(criteria.getUnitPrice(), ProcurementInformation_.unitPrice),
                    buildStringSpecification(criteria.getMemo(), ProcurementInformation_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), ProcurementInformation_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProcurementInformation_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProcurementInformation_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProcurementInformation_.lastModifiedDate),
                    buildSpecification(criteria.getRequesterId(), root ->
                        root.join(ProcurementInformation_.requester, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getMaterialInventoryId(), root ->
                        root.join(ProcurementInformation_.materialInventory, JoinType.LEFT).get(MaterialInventory_.id)
                    ),
                    buildSpecification(criteria.getCurrencyId(), root ->
                        root.join(ProcurementInformation_.currency, JoinType.LEFT).get(Currency_.id)
                    ),
                    buildSpecification(criteria.getPurchaseRequestPriorityId(), root ->
                        root.join(ProcurementInformation_.purchaseRequestPriority, JoinType.LEFT).get(PurchaseRequestPriority_.id)
                    ),
                    buildSpecification(criteria.getPurchaseRequestCategoryId(), root ->
                        root.join(ProcurementInformation_.purchaseRequestCategory, JoinType.LEFT).get(PurchaseRequestCategory_.id)
                    ),
                    buildSpecification(criteria.getSupplierId(), root ->
                        root.join(ProcurementInformation_.supplier, JoinType.LEFT).get(Organization_.id)
                    ),
                    buildSpecification(criteria.getMaterialInstockId(), root ->
                        root.join(ProcurementInformation_.materialInstocks, JoinType.LEFT).get(MaterialInstock_.id)
                    )
                )
            );
        }
        return specification;
    }
}
