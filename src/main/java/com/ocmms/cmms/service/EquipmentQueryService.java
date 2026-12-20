package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.repository.EquipmentRepository;
import com.ocmms.cmms.service.criteria.EquipmentCriteria;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.mapper.EquipmentMapper;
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
 * Service for executing complex queries for {@link Equipment} entities in the database.
 * The main input is a {@link EquipmentCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link EquipmentDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class EquipmentQueryService extends QueryService<Equipment> {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentQueryService.class);

    private final EquipmentRepository equipmentRepository;

    private final EquipmentMapper equipmentMapper;

    public EquipmentQueryService(EquipmentRepository equipmentRepository, EquipmentMapper equipmentMapper) {
        this.equipmentRepository = equipmentRepository;
        this.equipmentMapper = equipmentMapper;
    }

    /**
     * Return a {@link Page} of {@link EquipmentDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<EquipmentDTO> findByCriteria(EquipmentCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Equipment> specification = createSpecification(criteria);
        return equipmentRepository.findAll(specification, page).map(equipmentMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(EquipmentCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Equipment> specification = createSpecification(criteria);
        return equipmentRepository.count(specification);
    }

    /**
     * Function to convert {@link EquipmentCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Equipment> createSpecification(EquipmentCriteria criteria) {
        Specification<Equipment> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(Equipment_.manufacturer, JoinType.LEFT);
                root.fetch(Equipment_.plantSection, JoinType.LEFT);
                root.fetch(Equipment_.equipmentCategory, JoinType.LEFT);
                root.fetch(Equipment_.equipmentType, JoinType.LEFT);
                root.fetch(Equipment_.plantLocation, JoinType.LEFT);
                root.fetch(Equipment_.weightUom, JoinType.LEFT);
                root.fetch(Equipment_.procurementInformation, JoinType.LEFT);
                root.fetch(Equipment_.ehssCriticalType, JoinType.LEFT);
                root.fetch(Equipment_.regulatoryType, JoinType.LEFT);
                root.fetch(Equipment_.equipmentStatus, JoinType.LEFT);
                root.fetch(Equipment_.owner, JoinType.LEFT);
                root.fetch(Equipment_.fixedAsset, JoinType.LEFT);
                root.fetch(Equipment_.materialInventory, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), Equipment_.id),
                    buildStringSpecification(criteria.getTag(), Equipment_.tag),
                    buildStringSpecification(criteria.getDescription(), Equipment_.description),
                    buildStringSpecification(criteria.getModelNumber(), Equipment_.modelNumber),
                    buildStringSpecification(criteria.getSerialNumber(), Equipment_.serialNumber),
                    buildStringSpecification(criteria.getMemo(), Equipment_.memo),
                    buildRangeSpecification(criteria.getManufactureDate(), Equipment_.manufactureDate),
                    buildStringSpecification(criteria.getDimension(), Equipment_.dimension),
                    buildStringSpecification(criteria.getGrossWeight(), Equipment_.grossWeight),
                    buildRangeSpecification(criteria.getOnServiceDate(), Equipment_.onServiceDate),
                    buildSpecification(criteria.getEhssCritical(), Equipment_.ehssCritical),
                    buildSpecification(criteria.getRegulatory(), Equipment_.regulatory),
                    buildRangeSpecification(criteria.getWarrantyStartDate(), Equipment_.warrantyStartDate),
                    buildRangeSpecification(criteria.getWarrantyEndDate(), Equipment_.warrantyEndDate),
                    buildRangeSpecification(criteria.getDisposedDate(), Equipment_.disposedDate),
                    buildStringSpecification(criteria.getCreatedBy(), Equipment_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), Equipment_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), Equipment_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), Equipment_.lastModifiedDate),
                    buildSpecification(criteria.getManufacturerId(), root ->
                        root.join(Equipment_.manufacturer, JoinType.LEFT).get(Organization_.id)
                    ),
                    buildSpecification(criteria.getPlantSectionId(), root ->
                        root.join(Equipment_.plantSection, JoinType.LEFT).get(PlantSection_.id)
                    ),
                    buildSpecification(criteria.getEquipmentCategoryId(), root ->
                        root.join(Equipment_.equipmentCategory, JoinType.LEFT).get(EquipmentCategory_.id)
                    ),
                    buildSpecification(criteria.getEquipmentTypeId(), root ->
                        root.join(Equipment_.equipmentType, JoinType.LEFT).get(EquipmentType_.id)
                    ),
                    buildSpecification(criteria.getPlantLocationId(), root ->
                        root.join(Equipment_.plantLocation, JoinType.LEFT).get(PlantLocation_.id)
                    ),
                    buildSpecification(criteria.getWeightUomId(), root ->
                        root.join(Equipment_.weightUom, JoinType.LEFT).get(UnitOfMeasure_.id)
                    ),
                    buildSpecification(criteria.getProcurementInformationId(), root ->
                        root.join(Equipment_.procurementInformation, JoinType.LEFT).get(ProcurementInformation_.id)
                    ),
                    buildSpecification(criteria.getEhssCriticalTypeId(), root ->
                        root.join(Equipment_.ehssCriticalType, JoinType.LEFT).get(EhssCriticalType_.id)
                    ),
                    buildSpecification(criteria.getRegulatoryTypeId(), root ->
                        root.join(Equipment_.regulatoryType, JoinType.LEFT).get(RegulatoryType_.id)
                    ),
                    buildSpecification(criteria.getEquipmentStatusId(), root ->
                        root.join(Equipment_.equipmentStatus, JoinType.LEFT).get(EquipmentStatus_.id)
                    ),
                    buildSpecification(criteria.getOwnerId(), root ->
                        root.join(Equipment_.owner, JoinType.LEFT).get(OrganizationMember_.id)
                    ),
                    buildSpecification(criteria.getFixedAssetId(), root ->
                        root.join(Equipment_.fixedAsset, JoinType.LEFT).get(FixedAsset_.id)
                    ),
                    buildSpecification(criteria.getMaterialInventoryId(), root ->
                        root.join(Equipment_.materialInventory, JoinType.LEFT).get(MaterialInventory_.id)
                    ),
                    buildSpecification(criteria.getWorkTaskId(), root -> root.join(Equipment_.workTasks, JoinType.LEFT).get(WorkTask_.id))
                )
            );
        }
        return specification;
    }
}
