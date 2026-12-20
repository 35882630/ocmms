package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.UtilityMeter;
import com.ocmms.cmms.repository.UtilityMeterRepository;
import com.ocmms.cmms.service.criteria.UtilityMeterCriteria;
import com.ocmms.cmms.service.dto.UtilityMeterDTO;
import com.ocmms.cmms.service.mapper.UtilityMeterMapper;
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
 * Service for executing complex queries for {@link UtilityMeter} entities in the database.
 * The main input is a {@link UtilityMeterCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link UtilityMeterDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class UtilityMeterQueryService extends QueryService<UtilityMeter> {

    private static final Logger LOG = LoggerFactory.getLogger(UtilityMeterQueryService.class);

    private final UtilityMeterRepository utilityMeterRepository;

    private final UtilityMeterMapper utilityMeterMapper;

    public UtilityMeterQueryService(UtilityMeterRepository utilityMeterRepository, UtilityMeterMapper utilityMeterMapper) {
        this.utilityMeterRepository = utilityMeterRepository;
        this.utilityMeterMapper = utilityMeterMapper;
    }

    /**
     * Return a {@link Page} of {@link UtilityMeterDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<UtilityMeterDTO> findByCriteria(UtilityMeterCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<UtilityMeter> specification = createSpecification(criteria);
        return utilityMeterRepository.findAll(specification, page).map(utilityMeterMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(UtilityMeterCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<UtilityMeter> specification = createSpecification(criteria);
        return utilityMeterRepository.count(specification);
    }

    /**
     * Function to convert {@link UtilityMeterCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<UtilityMeter> createSpecification(UtilityMeterCriteria criteria) {
        Specification<UtilityMeter> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(UtilityMeter_.unit, JoinType.LEFT);
                root.fetch(UtilityMeter_.plantSection, JoinType.LEFT);
                root.fetch(UtilityMeter_.functionalLocation, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), UtilityMeter_.id),
                    buildStringSpecification(criteria.getMeterCode(), UtilityMeter_.meterCode),
                    buildStringSpecification(criteria.getName(), UtilityMeter_.name),
                    buildSpecification(criteria.getUtilityType(), UtilityMeter_.utilityType),
                    buildStringSpecification(criteria.getSerialNumber(), UtilityMeter_.serialNumber),
                    buildSpecification(criteria.getReadingMode(), UtilityMeter_.readingMode),
                    buildRangeSpecification(criteria.getMultiplier(), UtilityMeter_.multiplier),
                    buildRangeSpecification(criteria.getInstallationDate(), UtilityMeter_.installationDate),
                    buildSpecification(criteria.getActive(), UtilityMeter_.active),
                    buildRangeSpecification(criteria.getLastReadingAt(), UtilityMeter_.lastReadingAt),
                    buildStringSpecification(criteria.getCreatedBy(), UtilityMeter_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), UtilityMeter_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), UtilityMeter_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), UtilityMeter_.lastModifiedDate),
                    buildSpecification(criteria.getUnitId(), root -> root.join(UtilityMeter_.unit, JoinType.LEFT).get(UnitOfMeasure_.id)),
                    buildSpecification(criteria.getPlantSectionId(), root ->
                        root.join(UtilityMeter_.plantSection, JoinType.LEFT).get(PlantSection_.id)
                    ),
                    buildSpecification(criteria.getFunctionalLocationId(), root ->
                        root.join(UtilityMeter_.functionalLocation, JoinType.LEFT).get(FunctionalLocation_.id)
                    )
                )
            );
        }
        return specification;
    }
}
