package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class EquipmentCriteriaTest {

    @Test
    void newEquipmentCriteriaHasAllFiltersNullTest() {
        var equipmentCriteria = new EquipmentCriteria();
        assertThat(equipmentCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void equipmentCriteriaFluentMethodsCreatesFiltersTest() {
        var equipmentCriteria = new EquipmentCriteria();

        setAllFilters(equipmentCriteria);

        assertThat(equipmentCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void equipmentCriteriaCopyCreatesNullFilterTest() {
        var equipmentCriteria = new EquipmentCriteria();
        var copy = equipmentCriteria.copy();

        assertThat(equipmentCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(equipmentCriteria)
        );
    }

    @Test
    void equipmentCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var equipmentCriteria = new EquipmentCriteria();
        setAllFilters(equipmentCriteria);

        var copy = equipmentCriteria.copy();

        assertThat(equipmentCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(equipmentCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var equipmentCriteria = new EquipmentCriteria();

        assertThat(equipmentCriteria).hasToString("EquipmentCriteria{}");
    }

    private static void setAllFilters(EquipmentCriteria equipmentCriteria) {
        equipmentCriteria.id();
        equipmentCriteria.tag();
        equipmentCriteria.description();
        equipmentCriteria.modelNumber();
        equipmentCriteria.serialNumber();
        equipmentCriteria.memo();
        equipmentCriteria.manufactureDate();
        equipmentCriteria.dimension();
        equipmentCriteria.grossWeight();
        equipmentCriteria.onServiceDate();
        equipmentCriteria.ehssCritical();
        equipmentCriteria.regulatory();
        equipmentCriteria.warrantyStartDate();
        equipmentCriteria.warrantyEndDate();
        equipmentCriteria.disposedDate();
        equipmentCriteria.createdBy();
        equipmentCriteria.createdDate();
        equipmentCriteria.lastModifiedBy();
        equipmentCriteria.lastModifiedDate();
        equipmentCriteria.manufacturerId();
        equipmentCriteria.plantSectionId();
        equipmentCriteria.equipmentCategoryId();
        equipmentCriteria.equipmentTypeId();
        equipmentCriteria.plantLocationId();
        equipmentCriteria.weightUomId();
        equipmentCriteria.procurementInformationId();
        equipmentCriteria.ehssCriticalTypeId();
        equipmentCriteria.regulatoryTypeId();
        equipmentCriteria.equipmentStatusId();
        equipmentCriteria.ownerId();
        equipmentCriteria.fixedAssetId();
        equipmentCriteria.materialInventoryId();
        equipmentCriteria.workTaskId();
        equipmentCriteria.distinct();
    }

    private static Condition<EquipmentCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTag()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getModelNumber()) &&
                condition.apply(criteria.getSerialNumber()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getManufactureDate()) &&
                condition.apply(criteria.getDimension()) &&
                condition.apply(criteria.getGrossWeight()) &&
                condition.apply(criteria.getOnServiceDate()) &&
                condition.apply(criteria.getEhssCritical()) &&
                condition.apply(criteria.getRegulatory()) &&
                condition.apply(criteria.getWarrantyStartDate()) &&
                condition.apply(criteria.getWarrantyEndDate()) &&
                condition.apply(criteria.getDisposedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getManufacturerId()) &&
                condition.apply(criteria.getPlantSectionId()) &&
                condition.apply(criteria.getEquipmentCategoryId()) &&
                condition.apply(criteria.getEquipmentTypeId()) &&
                condition.apply(criteria.getPlantLocationId()) &&
                condition.apply(criteria.getWeightUomId()) &&
                condition.apply(criteria.getProcurementInformationId()) &&
                condition.apply(criteria.getEhssCriticalTypeId()) &&
                condition.apply(criteria.getRegulatoryTypeId()) &&
                condition.apply(criteria.getEquipmentStatusId()) &&
                condition.apply(criteria.getOwnerId()) &&
                condition.apply(criteria.getFixedAssetId()) &&
                condition.apply(criteria.getMaterialInventoryId()) &&
                condition.apply(criteria.getWorkTaskId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<EquipmentCriteria> copyFiltersAre(EquipmentCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTag(), copy.getTag()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getModelNumber(), copy.getModelNumber()) &&
                condition.apply(criteria.getSerialNumber(), copy.getSerialNumber()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getManufactureDate(), copy.getManufactureDate()) &&
                condition.apply(criteria.getDimension(), copy.getDimension()) &&
                condition.apply(criteria.getGrossWeight(), copy.getGrossWeight()) &&
                condition.apply(criteria.getOnServiceDate(), copy.getOnServiceDate()) &&
                condition.apply(criteria.getEhssCritical(), copy.getEhssCritical()) &&
                condition.apply(criteria.getRegulatory(), copy.getRegulatory()) &&
                condition.apply(criteria.getWarrantyStartDate(), copy.getWarrantyStartDate()) &&
                condition.apply(criteria.getWarrantyEndDate(), copy.getWarrantyEndDate()) &&
                condition.apply(criteria.getDisposedDate(), copy.getDisposedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getManufacturerId(), copy.getManufacturerId()) &&
                condition.apply(criteria.getPlantSectionId(), copy.getPlantSectionId()) &&
                condition.apply(criteria.getEquipmentCategoryId(), copy.getEquipmentCategoryId()) &&
                condition.apply(criteria.getEquipmentTypeId(), copy.getEquipmentTypeId()) &&
                condition.apply(criteria.getPlantLocationId(), copy.getPlantLocationId()) &&
                condition.apply(criteria.getWeightUomId(), copy.getWeightUomId()) &&
                condition.apply(criteria.getProcurementInformationId(), copy.getProcurementInformationId()) &&
                condition.apply(criteria.getEhssCriticalTypeId(), copy.getEhssCriticalTypeId()) &&
                condition.apply(criteria.getRegulatoryTypeId(), copy.getRegulatoryTypeId()) &&
                condition.apply(criteria.getEquipmentStatusId(), copy.getEquipmentStatusId()) &&
                condition.apply(criteria.getOwnerId(), copy.getOwnerId()) &&
                condition.apply(criteria.getFixedAssetId(), copy.getFixedAssetId()) &&
                condition.apply(criteria.getMaterialInventoryId(), copy.getMaterialInventoryId()) &&
                condition.apply(criteria.getWorkTaskId(), copy.getWorkTaskId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
