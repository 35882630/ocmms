package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.UtilityCostRecord;
import com.ocmms.cmms.repository.UtilityCostRecordRepository;
import com.ocmms.cmms.service.criteria.UtilityCostRecordCriteria;
import com.ocmms.cmms.service.dto.UtilityCostRecordDTO;
import com.ocmms.cmms.service.mapper.UtilityCostRecordMapper;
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
 * Service for executing complex queries for {@link UtilityCostRecord} entities in the database.
 * The main input is a {@link UtilityCostRecordCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link UtilityCostRecordDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class UtilityCostRecordQueryService extends QueryService<UtilityCostRecord> {

    private static final Logger LOG = LoggerFactory.getLogger(UtilityCostRecordQueryService.class);

    private final UtilityCostRecordRepository utilityCostRecordRepository;

    private final UtilityCostRecordMapper utilityCostRecordMapper;

    public UtilityCostRecordQueryService(
        UtilityCostRecordRepository utilityCostRecordRepository,
        UtilityCostRecordMapper utilityCostRecordMapper
    ) {
        this.utilityCostRecordRepository = utilityCostRecordRepository;
        this.utilityCostRecordMapper = utilityCostRecordMapper;
    }

    /**
     * Return a {@link Page} of {@link UtilityCostRecordDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<UtilityCostRecordDTO> findByCriteria(UtilityCostRecordCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<UtilityCostRecord> specification = createSpecification(criteria);
        return utilityCostRecordRepository.findAll(specification, page).map(utilityCostRecordMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(UtilityCostRecordCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<UtilityCostRecord> specification = createSpecification(criteria);
        return utilityCostRecordRepository.count(specification);
    }

    /**
     * Function to convert {@link UtilityCostRecordCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<UtilityCostRecord> createSpecification(UtilityCostRecordCriteria criteria) {
        Specification<UtilityCostRecord> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(UtilityCostRecord_.meter, JoinType.LEFT);
                root.fetch(UtilityCostRecord_.currency, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), UtilityCostRecord_.id),
                    buildStringSpecification(criteria.getCostRecordCode(), UtilityCostRecord_.costRecordCode),
                    buildSpecification(criteria.getUtilityType(), UtilityCostRecord_.utilityType),
                    buildSpecification(criteria.getCostType(), UtilityCostRecord_.costType),
                    buildRangeSpecification(criteria.getPeriodStart(), UtilityCostRecord_.periodStart),
                    buildRangeSpecification(criteria.getPeriodEnd(), UtilityCostRecord_.periodEnd),
                    buildRangeSpecification(criteria.getUsageQuantity(), UtilityCostRecord_.usageQuantity),
                    buildRangeSpecification(criteria.getUnitPrice(), UtilityCostRecord_.unitPrice),
                    buildRangeSpecification(criteria.getFixedCharge(), UtilityCostRecord_.fixedCharge),
                    buildRangeSpecification(criteria.getTaxAmount(), UtilityCostRecord_.taxAmount),
                    buildRangeSpecification(criteria.getTotalAmount(), UtilityCostRecord_.totalAmount),
                    buildStringSpecification(criteria.getInvoiceNumber(), UtilityCostRecord_.invoiceNumber),
                    buildRangeSpecification(criteria.getRecordedAt(), UtilityCostRecord_.recordedAt),
                    buildStringSpecification(criteria.getMemo(), UtilityCostRecord_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), UtilityCostRecord_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), UtilityCostRecord_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), UtilityCostRecord_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), UtilityCostRecord_.lastModifiedDate),
                    buildSpecification(criteria.getMeterId(), root ->
                        root.join(UtilityCostRecord_.meter, JoinType.LEFT).get(UtilityMeter_.id)
                    ),
                    buildSpecification(criteria.getCurrencyId(), root ->
                        root.join(UtilityCostRecord_.currency, JoinType.LEFT).get(Currency_.id)
                    )
                )
            );
        }
        return specification;
    }
}
