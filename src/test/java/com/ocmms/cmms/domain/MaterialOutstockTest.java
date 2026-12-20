package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialInstockTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInventoryTestSamples.*;
import static com.ocmms.cmms.domain.MaterialOutstockTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ProcurementInformationTestSamples.*;
import static com.ocmms.cmms.domain.WorkTaskTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialOutstockTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialOutstock.class);
        MaterialOutstock materialOutstock1 = getMaterialOutstockSample1();
        MaterialOutstock materialOutstock2 = new MaterialOutstock();
        assertThat(materialOutstock1).isNotEqualTo(materialOutstock2);

        materialOutstock2.setId(materialOutstock1.getId());
        assertThat(materialOutstock1).isEqualTo(materialOutstock2);

        materialOutstock2 = getMaterialOutstockSample2();
        assertThat(materialOutstock1).isNotEqualTo(materialOutstock2);
    }

    @Test
    void receiverTest() {
        MaterialOutstock materialOutstock = getMaterialOutstockRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        materialOutstock.setReceiver(organizationMemberBack);
        assertThat(materialOutstock.getReceiver()).isEqualTo(organizationMemberBack);

        materialOutstock.receiver(null);
        assertThat(materialOutstock.getReceiver()).isNull();
    }

    @Test
    void keeperTest() {
        MaterialOutstock materialOutstock = getMaterialOutstockRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        materialOutstock.setKeeper(organizationMemberBack);
        assertThat(materialOutstock.getKeeper()).isEqualTo(organizationMemberBack);

        materialOutstock.keeper(null);
        assertThat(materialOutstock.getKeeper()).isNull();
    }

    @Test
    void workTaskTest() {
        MaterialOutstock materialOutstock = getMaterialOutstockRandomSampleGenerator();
        WorkTask workTaskBack = getWorkTaskRandomSampleGenerator();

        materialOutstock.setWorkTask(workTaskBack);
        assertThat(materialOutstock.getWorkTask()).isEqualTo(workTaskBack);

        materialOutstock.workTask(null);
        assertThat(materialOutstock.getWorkTask()).isNull();
    }

    @Test
    void materialInstockTest() {
        MaterialOutstock materialOutstock = getMaterialOutstockRandomSampleGenerator();
        MaterialInstock materialInstockBack = getMaterialInstockRandomSampleGenerator();

        materialOutstock.setMaterialInstock(materialInstockBack);
        assertThat(materialOutstock.getMaterialInstock()).isEqualTo(materialInstockBack);

        materialOutstock.materialInstock(null);
        assertThat(materialOutstock.getMaterialInstock()).isNull();
    }

    @Test
    void materialInventoryTest() {
        MaterialOutstock materialOutstock = getMaterialOutstockRandomSampleGenerator();
        MaterialInventory materialInventoryBack = getMaterialInventoryRandomSampleGenerator();

        materialOutstock.setMaterialInventory(materialInventoryBack);
        assertThat(materialOutstock.getMaterialInventory()).isEqualTo(materialInventoryBack);

        materialOutstock.materialInventory(null);
        assertThat(materialOutstock.getMaterialInventory()).isNull();
    }

    @Test
    void procurementInformationTest() {
        MaterialOutstock materialOutstock = getMaterialOutstockRandomSampleGenerator();
        ProcurementInformation procurementInformationBack = getProcurementInformationRandomSampleGenerator();

        materialOutstock.setProcurementInformation(procurementInformationBack);
        assertThat(materialOutstock.getProcurementInformation()).isEqualTo(procurementInformationBack);

        materialOutstock.procurementInformation(null);
        assertThat(materialOutstock.getProcurementInformation()).isNull();
    }
}
