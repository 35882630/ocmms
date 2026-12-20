package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.ProcessAlarmDefinition;
import com.ocmms.cmms.repository.ProcessAlarmDefinitionRepository;
import com.ocmms.cmms.service.criteria.ProcessAlarmDefinitionCriteria;
import com.ocmms.cmms.service.dto.ProcessAlarmDefinitionDTO;
import com.ocmms.cmms.service.mapper.ProcessAlarmDefinitionMapper;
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
 * Service for executing complex queries for {@link ProcessAlarmDefinition} entities in the database.
 * The main input is a {@link ProcessAlarmDefinitionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProcessAlarmDefinitionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProcessAlarmDefinitionQueryService extends QueryService<ProcessAlarmDefinition> {

    private static final Logger LOG = LoggerFactory.getLogger(ProcessAlarmDefinitionQueryService.class);

    private final ProcessAlarmDefinitionRepository processAlarmDefinitionRepository;

    private final ProcessAlarmDefinitionMapper processAlarmDefinitionMapper;

    public ProcessAlarmDefinitionQueryService(
        ProcessAlarmDefinitionRepository processAlarmDefinitionRepository,
        ProcessAlarmDefinitionMapper processAlarmDefinitionMapper
    ) {
        this.processAlarmDefinitionRepository = processAlarmDefinitionRepository;
        this.processAlarmDefinitionMapper = processAlarmDefinitionMapper;
    }

    /**
     * Return a {@link Page} of {@link ProcessAlarmDefinitionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProcessAlarmDefinitionDTO> findByCriteria(ProcessAlarmDefinitionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProcessAlarmDefinition> specification = createSpecification(criteria);
        return processAlarmDefinitionRepository.findAll(specification, page).map(processAlarmDefinitionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProcessAlarmDefinitionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProcessAlarmDefinition> specification = createSpecification(criteria);
        return processAlarmDefinitionRepository.count(specification);
    }

    /**
     * Function to convert {@link ProcessAlarmDefinitionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProcessAlarmDefinition> createSpecification(ProcessAlarmDefinitionCriteria criteria) {
        Specification<ProcessAlarmDefinition> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(ProcessAlarmDefinition_.otDevice, JoinType.LEFT);
                root.fetch(ProcessAlarmDefinition_.equipment, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), ProcessAlarmDefinition_.id),
                    buildRangeSpecification(criteria.getSetValue(), ProcessAlarmDefinition_.setValue),
                    buildRangeSpecification(criteria.getLowLow(), ProcessAlarmDefinition_.lowLow),
                    buildRangeSpecification(criteria.getLow(), ProcessAlarmDefinition_.low),
                    buildRangeSpecification(criteria.getHigh(), ProcessAlarmDefinition_.high),
                    buildRangeSpecification(criteria.getHighHigh(), ProcessAlarmDefinition_.highHigh),
                    buildStringSpecification(criteria.getDescription(), ProcessAlarmDefinition_.description),
                    buildRangeSpecification(criteria.getAlarmDeadband(), ProcessAlarmDefinition_.alarmDeadband),
                    buildRangeSpecification(criteria.getOnDelay(), ProcessAlarmDefinition_.onDelay),
                    buildRangeSpecification(criteria.getOffDelay(), ProcessAlarmDefinition_.offDelay),
                    buildStringSpecification(criteria.getAlarmGroup(), ProcessAlarmDefinition_.alarmGroup),
                    buildStringSpecification(criteria.getAlarmMessage(), ProcessAlarmDefinition_.alarmMessage),
                    buildStringSpecification(criteria.getInterlockAction(), ProcessAlarmDefinition_.interlockAction),
                    buildStringSpecification(criteria.getRecommendAction(), ProcessAlarmDefinition_.recommendAction),
                    buildStringSpecification(criteria.getMemo(), ProcessAlarmDefinition_.memo),
                    buildStringSpecification(criteria.getAlarmAction(), ProcessAlarmDefinition_.alarmAction),
                    buildStringSpecification(criteria.getCreatedBy(), ProcessAlarmDefinition_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), ProcessAlarmDefinition_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), ProcessAlarmDefinition_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), ProcessAlarmDefinition_.lastModifiedDate),
                    buildSpecification(criteria.getOtDeviceId(), root ->
                        root.join(ProcessAlarmDefinition_.otDevice, JoinType.LEFT).get(OtDevice_.id)
                    ),
                    buildSpecification(criteria.getEquipmentId(), root ->
                        root.join(ProcessAlarmDefinition_.equipment, JoinType.LEFT).get(Equipment_.id)
                    )
                )
            );
        }
        return specification;
    }
}
