package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.FixedAssetInventoryItemTestSamples.*;
import static com.ocmms.cmms.domain.FixedAssetInventoryTestSamples.*;
import static com.ocmms.cmms.domain.FixedAssetTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.RfidTagTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FixedAssetInventoryItemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FixedAssetInventoryItem.class);
        FixedAssetInventoryItem fixedAssetInventoryItem1 = getFixedAssetInventoryItemSample1();
        FixedAssetInventoryItem fixedAssetInventoryItem2 = new FixedAssetInventoryItem();
        assertThat(fixedAssetInventoryItem1).isNotEqualTo(fixedAssetInventoryItem2);

        fixedAssetInventoryItem2.setId(fixedAssetInventoryItem1.getId());
        assertThat(fixedAssetInventoryItem1).isEqualTo(fixedAssetInventoryItem2);

        fixedAssetInventoryItem2 = getFixedAssetInventoryItemSample2();
        assertThat(fixedAssetInventoryItem1).isNotEqualTo(fixedAssetInventoryItem2);
    }

    @Test
    void inventoryTest() {
        FixedAssetInventoryItem fixedAssetInventoryItem = getFixedAssetInventoryItemRandomSampleGenerator();
        FixedAssetInventory fixedAssetInventoryBack = getFixedAssetInventoryRandomSampleGenerator();

        fixedAssetInventoryItem.setInventory(fixedAssetInventoryBack);
        assertThat(fixedAssetInventoryItem.getInventory()).isEqualTo(fixedAssetInventoryBack);

        fixedAssetInventoryItem.inventory(null);
        assertThat(fixedAssetInventoryItem.getInventory()).isNull();
    }

    @Test
    void fixedAssetTest() {
        FixedAssetInventoryItem fixedAssetInventoryItem = getFixedAssetInventoryItemRandomSampleGenerator();
        FixedAsset fixedAssetBack = getFixedAssetRandomSampleGenerator();

        fixedAssetInventoryItem.setFixedAsset(fixedAssetBack);
        assertThat(fixedAssetInventoryItem.getFixedAsset()).isEqualTo(fixedAssetBack);

        fixedAssetInventoryItem.fixedAsset(null);
        assertThat(fixedAssetInventoryItem.getFixedAsset()).isNull();
    }

    @Test
    void countedByTest() {
        FixedAssetInventoryItem fixedAssetInventoryItem = getFixedAssetInventoryItemRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        fixedAssetInventoryItem.setCountedBy(organizationMemberBack);
        assertThat(fixedAssetInventoryItem.getCountedBy()).isEqualTo(organizationMemberBack);

        fixedAssetInventoryItem.countedBy(null);
        assertThat(fixedAssetInventoryItem.getCountedBy()).isNull();
    }

    @Test
    void rfidTagTest() {
        FixedAssetInventoryItem fixedAssetInventoryItem = getFixedAssetInventoryItemRandomSampleGenerator();
        RfidTag rfidTagBack = getRfidTagRandomSampleGenerator();

        fixedAssetInventoryItem.setRfidTag(rfidTagBack);
        assertThat(fixedAssetInventoryItem.getRfidTag()).isEqualTo(rfidTagBack);

        fixedAssetInventoryItem.rfidTag(null);
        assertThat(fixedAssetInventoryItem.getRfidTag()).isNull();
    }
}
