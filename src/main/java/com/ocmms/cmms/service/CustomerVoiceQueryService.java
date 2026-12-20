package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.CustomerVoice;
import com.ocmms.cmms.repository.CustomerVoiceRepository;
import com.ocmms.cmms.service.criteria.CustomerVoiceCriteria;
import com.ocmms.cmms.service.dto.CustomerVoiceDTO;
import com.ocmms.cmms.service.mapper.CustomerVoiceMapper;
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
 * Service for executing complex queries for {@link CustomerVoice} entities in the database.
 * The main input is a {@link CustomerVoiceCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link CustomerVoiceDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class CustomerVoiceQueryService extends QueryService<CustomerVoice> {

    private static final Logger LOG = LoggerFactory.getLogger(CustomerVoiceQueryService.class);

    private final CustomerVoiceRepository customerVoiceRepository;

    private final CustomerVoiceMapper customerVoiceMapper;

    public CustomerVoiceQueryService(CustomerVoiceRepository customerVoiceRepository, CustomerVoiceMapper customerVoiceMapper) {
        this.customerVoiceRepository = customerVoiceRepository;
        this.customerVoiceMapper = customerVoiceMapper;
    }

    /**
     * Return a {@link Page} of {@link CustomerVoiceDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<CustomerVoiceDTO> findByCriteria(CustomerVoiceCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<CustomerVoice> specification = createSpecification(criteria);
        return customerVoiceRepository.findAll(specification, page).map(customerVoiceMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(CustomerVoiceCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<CustomerVoice> specification = createSpecification(criteria);
        return customerVoiceRepository.count(specification);
    }

    /**
     * Function to convert {@link CustomerVoiceCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<CustomerVoice> createSpecification(CustomerVoiceCriteria criteria) {
        Specification<CustomerVoice> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(CustomerVoice_.uom, JoinType.LEFT);
                root.fetch(CustomerVoice_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), CustomerVoice_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), CustomerVoice_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), CustomerVoice_.resultValue),
                    buildStringSpecification(criteria.getMemo(), CustomerVoice_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), CustomerVoice_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), CustomerVoice_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), CustomerVoice_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), CustomerVoice_.lastModifiedDate),
                    buildSpecification(criteria.getUomId(), root -> root.join(CustomerVoice_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(CustomerVoice_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
