package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.repository.SolarInverterRepository;
import com.ocmms.cmms.service.criteria.SolarInverterCriteria;
import com.ocmms.cmms.service.dto.SolarInverterDTO;
import com.ocmms.cmms.service.mapper.SolarInverterMapper;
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
 * Service for executing complex queries for {@link SolarInverter} entities in the database.
 * The main input is a {@link SolarInverterCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link SolarInverterDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SolarInverterQueryService extends QueryService<SolarInverter> {

    private static final Logger LOG = LoggerFactory.getLogger(SolarInverterQueryService.class);

    private final SolarInverterRepository solarInverterRepository;

    private final SolarInverterMapper solarInverterMapper;

    public SolarInverterQueryService(SolarInverterRepository solarInverterRepository, SolarInverterMapper solarInverterMapper) {
        this.solarInverterRepository = solarInverterRepository;
        this.solarInverterMapper = solarInverterMapper;
    }

    /**
     * Return a {@link Page} of {@link SolarInverterDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SolarInverterDTO> findByCriteria(SolarInverterCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<SolarInverter> specification = createSpecification(criteria);
        return solarInverterRepository.findAll(specification, page).map(solarInverterMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SolarInverterCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<SolarInverter> specification = createSpecification(criteria);
        return solarInverterRepository.count(specification);
    }

    /**
     * Function to convert {@link SolarInverterCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<SolarInverter> createSpecification(SolarInverterCriteria criteria) {
        Specification<SolarInverter> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(SolarInverter_.station, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), SolarInverter_.id),
                    buildStringSpecification(criteria.getInverterCode(), SolarInverter_.inverterCode),
                    buildStringSpecification(criteria.getSerialNumber(), SolarInverter_.serialNumber),
                    buildStringSpecification(criteria.getManufacturer(), SolarInverter_.manufacturer),
                    buildStringSpecification(criteria.getModel(), SolarInverter_.model),
                    buildRangeSpecification(criteria.getRatedAcPowerKw(), SolarInverter_.ratedAcPowerKw),
                    buildRangeSpecification(criteria.getMaxDcInputPowerKw(), SolarInverter_.maxDcInputPowerKw),
                    buildRangeSpecification(criteria.getRatedEfficiencyPct(), SolarInverter_.ratedEfficiencyPct),
                    buildRangeSpecification(criteria.getMpptCount(), SolarInverter_.mpptCount),
                    buildRangeSpecification(criteria.getCommissionedAt(), SolarInverter_.commissionedAt),
                    buildSpecification(criteria.getStatus(), SolarInverter_.status),
                    buildRangeSpecification(criteria.getLastCommunicationAt(), SolarInverter_.lastCommunicationAt),
                    buildStringSpecification(criteria.getCreatedBy(), SolarInverter_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), SolarInverter_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), SolarInverter_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), SolarInverter_.lastModifiedDate),
                    buildSpecification(criteria.getStationId(), root ->
                        root.join(SolarInverter_.station, JoinType.LEFT).get(SolarPowerStation_.id)
                    )
                )
            );
        }
        return specification;
    }
}
