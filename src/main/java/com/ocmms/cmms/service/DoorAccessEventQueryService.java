package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.DoorAccessEvent;
import com.ocmms.cmms.repository.DoorAccessEventRepository;
import com.ocmms.cmms.service.criteria.DoorAccessEventCriteria;
import com.ocmms.cmms.service.dto.DoorAccessEventDTO;
import com.ocmms.cmms.service.mapper.DoorAccessEventMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link DoorAccessEvent} entities in the database.
 * The main input is a {@link DoorAccessEventCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DoorAccessEventDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DoorAccessEventQueryService extends QueryService<DoorAccessEvent> {

    private static final Logger LOG = LoggerFactory.getLogger(DoorAccessEventQueryService.class);

    private final DoorAccessEventRepository doorAccessEventRepository;

    private final DoorAccessEventMapper doorAccessEventMapper;

    public DoorAccessEventQueryService(DoorAccessEventRepository doorAccessEventRepository, DoorAccessEventMapper doorAccessEventMapper) {
        this.doorAccessEventRepository = doorAccessEventRepository;
        this.doorAccessEventMapper = doorAccessEventMapper;
    }

    /**
     * Return a {@link Page} of {@link DoorAccessEventDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DoorAccessEventDTO> findByCriteria(DoorAccessEventCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DoorAccessEvent> specification = createSpecification(criteria);
        return doorAccessEventRepository.findAll(specification, page).map(doorAccessEventMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DoorAccessEventCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DoorAccessEvent> specification = createSpecification(criteria);
        return doorAccessEventRepository.count(specification);
    }

    /**
     * Function to convert {@link DoorAccessEventCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DoorAccessEvent> createSpecification(DoorAccessEventCriteria criteria) {
        Specification<DoorAccessEvent> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), DoorAccessEvent_.id),
                    buildStringSpecification(criteria.getEventId(), DoorAccessEvent_.eventId),
                    buildStringSpecification(criteria.getEventName(), DoorAccessEvent_.eventName),
                    buildRangeSpecification(criteria.getEventTime(), DoorAccessEvent_.eventTime),
                    buildStringSpecification(criteria.getPersonId(), DoorAccessEvent_.personId),
                    buildStringSpecification(criteria.getCardNo(), DoorAccessEvent_.cardNo),
                    buildStringSpecification(criteria.getPersonName(), DoorAccessEvent_.personName),
                    buildStringSpecification(criteria.getOrgIndexCode(), DoorAccessEvent_.orgIndexCode),
                    buildStringSpecification(criteria.getOrgName(), DoorAccessEvent_.orgName),
                    buildStringSpecification(criteria.getDoorName(), DoorAccessEvent_.doorName),
                    buildStringSpecification(criteria.getDoorIndexCode(), DoorAccessEvent_.doorIndexCode),
                    buildStringSpecification(criteria.getDoorRegionIndexCode(), DoorAccessEvent_.doorRegionIndexCode),
                    buildStringSpecification(criteria.getEventType(), DoorAccessEvent_.eventType),
                    buildStringSpecification(criteria.getReaderDevIndexCode(), DoorAccessEvent_.readerDevIndexCode),
                    buildStringSpecification(criteria.getReaderDevName(), DoorAccessEvent_.readerDevName),
                    buildStringSpecification(criteria.getDevIndexCode(), DoorAccessEvent_.devIndexCode),
                    buildStringSpecification(criteria.getJobNo(), DoorAccessEvent_.jobNo),
                    buildSpecification(criteria.getAlarm(), DoorAccessEvent_.alarm),
                    buildRangeSpecification(criteria.getReceiveTime(), DoorAccessEvent_.receiveTime),
                    buildSpecification(criteria.getEventAlarm(), DoorAccessEvent_.eventAlarm),
                    buildStringSpecification(criteria.getInAndOutType(), DoorAccessEvent_.inAndOutType),
                    buildStringSpecification(criteria.getCreatedBy(), DoorAccessEvent_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), DoorAccessEvent_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), DoorAccessEvent_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), DoorAccessEvent_.lastModifiedDate)
                )
            );
        }
        return specification;
    }
}
