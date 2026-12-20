package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.RfidReadRecord;
import com.ocmms.cmms.repository.RfidReadRecordRepository;
import com.ocmms.cmms.service.criteria.RfidReadRecordCriteria;
import com.ocmms.cmms.service.dto.RfidReadRecordDTO;
import com.ocmms.cmms.service.mapper.RfidReadRecordMapper;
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
 * Service for executing complex queries for {@link RfidReadRecord} entities in the database.
 * The main input is a {@link RfidReadRecordCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link RfidReadRecordDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RfidReadRecordQueryService extends QueryService<RfidReadRecord> {

    private static final Logger LOG = LoggerFactory.getLogger(RfidReadRecordQueryService.class);

    private final RfidReadRecordRepository rfidReadRecordRepository;

    private final RfidReadRecordMapper rfidReadRecordMapper;

    public RfidReadRecordQueryService(RfidReadRecordRepository rfidReadRecordRepository, RfidReadRecordMapper rfidReadRecordMapper) {
        this.rfidReadRecordRepository = rfidReadRecordRepository;
        this.rfidReadRecordMapper = rfidReadRecordMapper;
    }

    /**
     * Return a {@link Page} of {@link RfidReadRecordDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RfidReadRecordDTO> findByCriteria(RfidReadRecordCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RfidReadRecord> specification = createSpecification(criteria);
        return rfidReadRecordRepository.findAll(specification, page).map(rfidReadRecordMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RfidReadRecordCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<RfidReadRecord> specification = createSpecification(criteria);
        return rfidReadRecordRepository.count(specification);
    }

    /**
     * Function to convert {@link RfidReadRecordCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RfidReadRecord> createSpecification(RfidReadRecordCriteria criteria) {
        Specification<RfidReadRecord> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(RfidReadRecord_.rfidTag, JoinType.LEFT);
                root.fetch(RfidReadRecord_.functionalLocationAtRead, JoinType.LEFT);
                root.fetch(RfidReadRecord_.warehouseAtRead, JoinType.LEFT);
                root.fetch(RfidReadRecord_.terminal, JoinType.LEFT);
                root.fetch(RfidReadRecord_.equipment, JoinType.LEFT);
                root.fetch(RfidReadRecord_.member, JoinType.LEFT);
                root.fetch(RfidReadRecord_.accessControlDoor, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), RfidReadRecord_.id),
                    buildStringSpecification(criteria.getSourceEventId(), RfidReadRecord_.sourceEventId),
                    buildStringSpecification(criteria.getTagUid(), RfidReadRecord_.tagUid),
                    buildSpecification(criteria.getEventType(), RfidReadRecord_.eventType),
                    buildRangeSpecification(criteria.getReadAt(), RfidReadRecord_.readAt),
                    buildRangeSpecification(criteria.getReceivedAt(), RfidReadRecord_.receivedAt),
                    buildRangeSpecification(criteria.getAntennaNumber(), RfidReadRecord_.antennaNumber),
                    buildRangeSpecification(criteria.getSignalStrength(), RfidReadRecord_.signalStrength),
                    buildRangeSpecification(criteria.getFrequencyMhz(), RfidReadRecord_.frequencyMhz),
                    buildSpecification(criteria.getProcessingStatus(), RfidReadRecord_.processingStatus),
                    buildStringSpecification(criteria.getProcessingMessage(), RfidReadRecord_.processingMessage),
                    buildSpecification(criteria.getTrackingStatusSnapshot(), RfidReadRecord_.trackingStatusSnapshot),
                    buildStringSpecification(criteria.getLocationNameAtRead(), RfidReadRecord_.locationNameAtRead),
                    buildStringSpecification(criteria.getCreatedBy(), RfidReadRecord_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), RfidReadRecord_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), RfidReadRecord_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), RfidReadRecord_.lastModifiedDate),
                    buildSpecification(criteria.getRfidTagId(), root -> root.join(RfidReadRecord_.rfidTag, JoinType.LEFT).get(RfidTag_.id)),
                    buildSpecification(criteria.getFunctionalLocationAtReadId(), root ->
                        root.join(RfidReadRecord_.functionalLocationAtRead, JoinType.LEFT).get(FunctionalLocation_.id)
                    ),
                    buildSpecification(criteria.getWarehouseAtReadId(), root ->
                        root.join(RfidReadRecord_.warehouseAtRead, JoinType.LEFT).get(Warehouse_.id)
                    ),
                    buildSpecification(criteria.getTerminalId(), root ->
                        root.join(RfidReadRecord_.terminal, JoinType.LEFT).get(RfidReaderTerminal_.id)
                    ),
                    buildSpecification(criteria.getEquipmentId(), root ->
                        root.join(RfidReadRecord_.equipment, JoinType.LEFT).get(Equipment_.id)
                    ),
                    buildSpecification(criteria.getMemberId(), root ->
                        root.join(RfidReadRecord_.member, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getAccessControlDoorId(), root ->
                        root.join(RfidReadRecord_.accessControlDoor, JoinType.LEFT).get(AccessControlDoor_.id)
                    )
                )
            );
        }
        return specification;
    }
}
