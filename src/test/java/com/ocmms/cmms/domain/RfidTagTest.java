package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EquipmentTestSamples.*;
import static com.ocmms.cmms.domain.FixedAssetTestSamples.*;
import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInventoryTestSamples.*;
import static com.ocmms.cmms.domain.RfidTagTestSamples.*;
import static com.ocmms.cmms.domain.WarehouseTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RfidTagTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RfidTag.class);
        RfidTag rfidTag1 = getRfidTagSample1();
        RfidTag rfidTag2 = new RfidTag();
        assertThat(rfidTag1).isNotEqualTo(rfidTag2);

        rfidTag2.setId(rfidTag1.getId());
        assertThat(rfidTag1).isEqualTo(rfidTag2);

        rfidTag2 = getRfidTagSample2();
        assertThat(rfidTag1).isNotEqualTo(rfidTag2);
    }

    @Test
    void equipmentTest() {
        RfidTag rfidTag = getRfidTagRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        rfidTag.setEquipment(equipmentBack);
        assertThat(rfidTag.getEquipment()).isEqualTo(equipmentBack);

        rfidTag.equipment(null);
        assertThat(rfidTag.getEquipment()).isNull();
    }

    @Test
    void materialInventoryTest() {
        RfidTag rfidTag = getRfidTagRandomSampleGenerator();
        MaterialInventory materialInventoryBack = getMaterialInventoryRandomSampleGenerator();

        rfidTag.setMaterialInventory(materialInventoryBack);
        assertThat(rfidTag.getMaterialInventory()).isEqualTo(materialInventoryBack);

        rfidTag.materialInventory(null);
        assertThat(rfidTag.getMaterialInventory()).isNull();
    }

    @Test
    void fixedAssetTest() {
        RfidTag rfidTag = getRfidTagRandomSampleGenerator();
        FixedAsset fixedAssetBack = getFixedAssetRandomSampleGenerator();

        rfidTag.setFixedAsset(fixedAssetBack);
        assertThat(rfidTag.getFixedAsset()).isEqualTo(fixedAssetBack);

        rfidTag.fixedAsset(null);
        assertThat(rfidTag.getFixedAsset()).isNull();
    }

    @Test
    void lastKnownFunctionalLocationTest() {
        RfidTag rfidTag = getRfidTagRandomSampleGenerator();
        FunctionalLocation functionalLocationBack = getFunctionalLocationRandomSampleGenerator();

        rfidTag.setLastKnownFunctionalLocation(functionalLocationBack);
        assertThat(rfidTag.getLastKnownFunctionalLocation()).isEqualTo(functionalLocationBack);

        rfidTag.lastKnownFunctionalLocation(null);
        assertThat(rfidTag.getLastKnownFunctionalLocation()).isNull();
    }

    @Test
    void lastKnownWarehouseTest() {
        RfidTag rfidTag = getRfidTagRandomSampleGenerator();
        Warehouse warehouseBack = getWarehouseRandomSampleGenerator();

        rfidTag.setLastKnownWarehouse(warehouseBack);
        assertThat(rfidTag.getLastKnownWarehouse()).isEqualTo(warehouseBack);

        rfidTag.lastKnownWarehouse(null);
        assertThat(rfidTag.getLastKnownWarehouse()).isNull();
    }
}
