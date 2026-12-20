package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.RfidReaderTerminal;
import com.ocmms.cmms.repository.RfidReaderTerminalRepository;
import com.ocmms.cmms.service.criteria.RfidReaderTerminalCriteria;
import com.ocmms.cmms.service.dto.RfidReaderTerminalDTO;
import com.ocmms.cmms.service.mapper.RfidReaderTerminalMapper;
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
 * Service for executing complex queries for {@link RfidReaderTerminal} entities in the database.
 * The main input is a {@link RfidReaderTerminalCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link RfidReaderTerminalDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RfidReaderTerminalQueryService extends QueryService<RfidReaderTerminal> {

    private static final Logger LOG = LoggerFactory.getLogger(RfidReaderTerminalQueryService.class);

    private final RfidReaderTerminalRepository rfidReaderTerminalRepository;

    private final RfidReaderTerminalMapper rfidReaderTerminalMapper;

    public RfidReaderTerminalQueryService(
        RfidReaderTerminalRepository rfidReaderTerminalRepository,
        RfidReaderTerminalMapper rfidReaderTerminalMapper
    ) {
        this.rfidReaderTerminalRepository = rfidReaderTerminalRepository;
        this.rfidReaderTerminalMapper = rfidReaderTerminalMapper;
    }

    /**
     * Return a {@link Page} of {@link RfidReaderTerminalDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RfidReaderTerminalDTO> findByCriteria(RfidReaderTerminalCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RfidReaderTerminal> specification = createSpecification(criteria);
        return rfidReaderTerminalRepository.findAll(specification, page).map(rfidReaderTerminalMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RfidReaderTerminalCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<RfidReaderTerminal> specification = createSpecification(criteria);
        return rfidReaderTerminalRepository.count(specification);
    }

    /**
     * Function to convert {@link RfidReaderTerminalCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RfidReaderTerminal> createSpecification(RfidReaderTerminalCriteria criteria) {
        Specification<RfidReaderTerminal> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(RfidReaderTerminal_.warehouse, JoinType.LEFT);
                root.fetch(RfidReaderTerminal_.functionalLocation, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), RfidReaderTerminal_.id),
                    buildStringSpecification(criteria.getTerminalCode(), RfidReaderTerminal_.terminalCode),
                    buildStringSpecification(criteria.getName(), RfidReaderTerminal_.name),
                    buildStringSpecification(criteria.getManufacturer(), RfidReaderTerminal_.manufacturer),
                    buildStringSpecification(criteria.getModel(), RfidReaderTerminal_.model),
                    buildStringSpecification(criteria.getSerialNumber(), RfidReaderTerminal_.serialNumber),
                    buildSpecification(criteria.getTerminalType(), RfidReaderTerminal_.terminalType),
                    buildSpecification(criteria.getProtocol(), RfidReaderTerminal_.protocol),
                    buildStringSpecification(criteria.getEndpointUrl(), RfidReaderTerminal_.endpointUrl),
                    buildStringSpecification(criteria.getCredentialReference(), RfidReaderTerminal_.credentialReference),
                    buildStringSpecification(criteria.getDecoderKey(), RfidReaderTerminal_.decoderKey),
                    buildStringSpecification(criteria.getConfiguration(), RfidReaderTerminal_.configuration),
                    buildRangeSpecification(criteria.getAntennaCount(), RfidReaderTerminal_.antennaCount),
                    buildStringSpecification(criteria.getFirmwareVersion(), RfidReaderTerminal_.firmwareVersion),
                    buildSpecification(criteria.getEnabled(), RfidReaderTerminal_.enabled),
                    buildRangeSpecification(criteria.getLastHeartbeatAt(), RfidReaderTerminal_.lastHeartbeatAt),
                    buildStringSpecification(criteria.getCreatedBy(), RfidReaderTerminal_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), RfidReaderTerminal_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), RfidReaderTerminal_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), RfidReaderTerminal_.lastModifiedDate),
                    buildSpecification(criteria.getWarehouseId(), root ->
                        root.join(RfidReaderTerminal_.warehouse, JoinType.LEFT).get(Warehouse_.id)
                    ),
                    buildSpecification(criteria.getFunctionalLocationId(), root ->
                        root.join(RfidReaderTerminal_.functionalLocation, JoinType.LEFT).get(FunctionalLocation_.id)
                    )
                )
            );
        }
        return specification;
    }
}
