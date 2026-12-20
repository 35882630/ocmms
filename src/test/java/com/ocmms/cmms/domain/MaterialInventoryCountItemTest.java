package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialInventoryCountItemTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInventoryCountTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInventoryTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialInventoryCountItemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialInventoryCountItem.class);
        MaterialInventoryCountItem materialInventoryCountItem1 = getMaterialInventoryCountItemSample1();
        MaterialInventoryCountItem materialInventoryCountItem2 = new MaterialInventoryCountItem();
        assertThat(materialInventoryCountItem1).isNotEqualTo(materialInventoryCountItem2);

        materialInventoryCountItem2.setId(materialInventoryCountItem1.getId());
        assertThat(materialInventoryCountItem1).isEqualTo(materialInventoryCountItem2);

        materialInventoryCountItem2 = getMaterialInventoryCountItemSample2();
        assertThat(materialInventoryCountItem1).isNotEqualTo(materialInventoryCountItem2);
    }

    @Test
    void materialInventoryCountTest() {
        MaterialInventoryCountItem materialInventoryCountItem = getMaterialInventoryCountItemRandomSampleGenerator();
        MaterialInventoryCount materialInventoryCountBack = getMaterialInventoryCountRandomSampleGenerator();

        materialInventoryCountItem.setMaterialInventoryCount(materialInventoryCountBack);
        assertThat(materialInventoryCountItem.getMaterialInventoryCount()).isEqualTo(materialInventoryCountBack);

        materialInventoryCountItem.materialInventoryCount(null);
        assertThat(materialInventoryCountItem.getMaterialInventoryCount()).isNull();
    }

    @Test
    void materialInventoryTest() {
        MaterialInventoryCountItem materialInventoryCountItem = getMaterialInventoryCountItemRandomSampleGenerator();
        MaterialInventory materialInventoryBack = getMaterialInventoryRandomSampleGenerator();

        materialInventoryCountItem.setMaterialInventory(materialInventoryBack);
        assertThat(materialInventoryCountItem.getMaterialInventory()).isEqualTo(materialInventoryBack);

        materialInventoryCountItem.materialInventory(null);
        assertThat(materialInventoryCountItem.getMaterialInventory()).isNull();
    }

    @Test
    void countedByTest() {
        MaterialInventoryCountItem materialInventoryCountItem = getMaterialInventoryCountItemRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        materialInventoryCountItem.setCountedBy(organizationMemberBack);
        assertThat(materialInventoryCountItem.getCountedBy()).isEqualTo(organizationMemberBack);

        materialInventoryCountItem.countedBy(null);
        assertThat(materialInventoryCountItem.getCountedBy()).isNull();
    }

    @Test
    void confirmedByTest() {
        MaterialInventoryCountItem materialInventoryCountItem = getMaterialInventoryCountItemRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        materialInventoryCountItem.setConfirmedBy(organizationMemberBack);
        assertThat(materialInventoryCountItem.getConfirmedBy()).isEqualTo(organizationMemberBack);

        materialInventoryCountItem.confirmedBy(null);
        assertThat(materialInventoryCountItem.getConfirmedBy()).isNull();
    }
}
