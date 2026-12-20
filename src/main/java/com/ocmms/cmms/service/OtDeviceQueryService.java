package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.OtDevice;
import com.ocmms.cmms.repository.OtDeviceRepository;
import com.ocmms.cmms.service.criteria.OtDeviceCriteria;
import com.ocmms.cmms.service.dto.OtDeviceDTO;
import com.ocmms.cmms.service.mapper.OtDeviceMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link OtDevice} entities in the database.
 * The main input is a {@link OtDeviceCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link OtDeviceDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class OtDeviceQueryService extends QueryService<OtDevice> {

    private static final Logger LOG = LoggerFactory.getLogger(OtDeviceQueryService.class);

    private final OtDeviceRepository otDeviceRepository;

    private final OtDeviceMapper otDeviceMapper;

    public OtDeviceQueryService(OtDeviceRepository otDeviceRepository, OtDeviceMapper otDeviceMapper) {
        this.otDeviceRepository = otDeviceRepository;
        this.otDeviceMapper = otDeviceMapper;
    }

    /**
     * Return a {@link Page} of {@link OtDeviceDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<OtDeviceDTO> findByCriteria(OtDeviceCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<OtDevice> specification = createSpecification(criteria);
        return otDeviceRepository.findAll(specification, page).map(otDeviceMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(OtDeviceCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<OtDevice> specification = createSpecification(criteria);
        return otDeviceRepository.count(specification);
    }

    /**
     * Function to convert {@link OtDeviceCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<OtDevice> createSpecification(OtDeviceCriteria criteria) {
        Specification<OtDevice> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), OtDevice_.id),
                    buildStringSpecification(criteria.getDescription(), OtDevice_.description),
                    buildStringSpecification(criteria.getName(), OtDevice_.name),
                    buildStringSpecification(criteria.getIpAddress(), OtDevice_.ipAddress),
                    buildStringSpecification(criteria.getMemo(), OtDevice_.memo),
                    buildStringSpecification(criteria.getModel(), OtDevice_.model),
                    buildStringSpecification(criteria.getLocation(), OtDevice_.location),
                    buildStringSpecification(criteria.getSubnetMask(), OtDevice_.subnetMask),
                    buildStringSpecification(criteria.getUserName(), OtDevice_.userName),
                    buildStringSpecification(criteria.getPassword(), OtDevice_.password),
                    buildStringSpecification(criteria.getCreatedBy(), OtDevice_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), OtDevice_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), OtDevice_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), OtDevice_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
