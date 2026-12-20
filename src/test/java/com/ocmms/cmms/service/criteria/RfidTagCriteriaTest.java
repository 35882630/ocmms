package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class RfidTagCriteriaTest {

    @Test
    void newRfidTagCriteriaHasAllFiltersNullTest() {
        var rfidTagCriteria = new RfidTagCriteria();
        assertThat(rfidTagCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void rfidTagCriteriaFluentMethodsCreatesFiltersTest() {
        var rfidTagCriteria = new RfidTagCriteria();

        setAllFilters(rfidTagCriteria);

        assertThat(rfidTagCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void rfidTagCriteriaCopyCreatesNullFilterTest() {
        var rfidTagCriteria = new RfidTagCriteria();
        var copy = rfidTagCriteria.copy();

        assertThat(rfidTagCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(rfidTagCriteria)
        );
    }

    @Test
    void rfidTagCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var rfidTagCriteria = new RfidTagCriteria();
        setAllFilters(rfidTagCriteria);

        var copy = rfidTagCriteria.copy();

        assertThat(rfidTagCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(rfidTagCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var rfidTagCriteria = new RfidTagCriteria();

        assertThat(rfidTagCriteria).hasToString("RfidTagCriteria{}");
    }

    private static void setAllFilters(RfidTagCriteria rfidTagCriteria) {
        rfidTagCriteria.id();
        rfidTagCriteria.tagUid();
        rfidTagCriteria.tid();
        rfidTagCriteria.tagType();
        rfidTagCriteria.goodsType();
        rfidTagCriteria.goodsCode();
        rfidTagCriteria.goodsName();
        rfidTagCriteria.tagStatus();
        rfidTagCriteria.trackingStatus();
        rfidTagCriteria.registeredAt();
        rfidTagCriteria.lastSeenAt();
        rfidTagCriteria.lastSignalStrength();
        rfidTagCriteria.lastEventType();
        rfidTagCriteria.createdBy();
        rfidTagCriteria.createdDate();
        rfidTagCriteria.lastModifiedBy();
        rfidTagCriteria.lastModifiedDate();
        rfidTagCriteria.equipmentId();
        rfidTagCriteria.materialInventoryId();
        rfidTagCriteria.fixedAssetId();
        rfidTagCriteria.lastKnownFunctionalLocationId();
        rfidTagCriteria.lastKnownWarehouseId();
        rfidTagCriteria.distinct();
    }

    private static Condition<RfidTagCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTagUid()) &&
                condition.apply(criteria.getTid()) &&
                condition.apply(criteria.getTagType()) &&
                condition.apply(criteria.getGoodsType()) &&
                condition.apply(criteria.getGoodsCode()) &&
                condition.apply(criteria.getGoodsName()) &&
                condition.apply(criteria.getTagStatus()) &&
                condition.apply(criteria.getTrackingStatus()) &&
                condition.apply(criteria.getRegisteredAt()) &&
                condition.apply(criteria.getLastSeenAt()) &&
                condition.apply(criteria.getLastSignalStrength()) &&
                condition.apply(criteria.getLastEventType()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getEquipmentId()) &&
                condition.apply(criteria.getMaterialInventoryId()) &&
                condition.apply(criteria.getFixedAssetId()) &&
                condition.apply(criteria.getLastKnownFunctionalLocationId()) &&
                condition.apply(criteria.getLastKnownWarehouseId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<RfidTagCriteria> copyFiltersAre(RfidTagCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTagUid(), copy.getTagUid()) &&
                condition.apply(criteria.getTid(), copy.getTid()) &&
                condition.apply(criteria.getTagType(), copy.getTagType()) &&
                condition.apply(criteria.getGoodsType(), copy.getGoodsType()) &&
                condition.apply(criteria.getGoodsCode(), copy.getGoodsCode()) &&
                condition.apply(criteria.getGoodsName(), copy.getGoodsName()) &&
                condition.apply(criteria.getTagStatus(), copy.getTagStatus()) &&
                condition.apply(criteria.getTrackingStatus(), copy.getTrackingStatus()) &&
                condition.apply(criteria.getRegisteredAt(), copy.getRegisteredAt()) &&
                condition.apply(criteria.getLastSeenAt(), copy.getLastSeenAt()) &&
                condition.apply(criteria.getLastSignalStrength(), copy.getLastSignalStrength()) &&
                condition.apply(criteria.getLastEventType(), copy.getLastEventType()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getEquipmentId(), copy.getEquipmentId()) &&
                condition.apply(criteria.getMaterialInventoryId(), copy.getMaterialInventoryId()) &&
                condition.apply(criteria.getFixedAssetId(), copy.getFixedAssetId()) &&
                condition.apply(criteria.getLastKnownFunctionalLocationId(), copy.getLastKnownFunctionalLocationId()) &&
                condition.apply(criteria.getLastKnownWarehouseId(), copy.getLastKnownWarehouseId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
