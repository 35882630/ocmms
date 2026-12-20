package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialInstockTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInventoryTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ProcurementInformationTestSamples.*;
import static com.ocmms.cmms.domain.StockLocationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialInstockTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialInstock.class);
        MaterialInstock materialInstock1 = getMaterialInstockSample1();
        MaterialInstock materialInstock2 = new MaterialInstock();
        assertThat(materialInstock1).isNotEqualTo(materialInstock2);

        materialInstock2.setId(materialInstock1.getId());
        assertThat(materialInstock1).isEqualTo(materialInstock2);

        materialInstock2 = getMaterialInstockSample2();
        assertThat(materialInstock1).isNotEqualTo(materialInstock2);
    }

    @Test
    void receiverTest() {
        MaterialInstock materialInstock = getMaterialInstockRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        materialInstock.setReceiver(organizationMemberBack);
        assertThat(materialInstock.getReceiver()).isEqualTo(organizationMemberBack);

        materialInstock.receiver(null);
        assertThat(materialInstock.getReceiver()).isNull();
    }

    @Test
    void procurementInformationTest() {
        MaterialInstock materialInstock = getMaterialInstockRandomSampleGenerator();
        ProcurementInformation procurementInformationBack = getProcurementInformationRandomSampleGenerator();

        materialInstock.setProcurementInformation(procurementInformationBack);
        assertThat(materialInstock.getProcurementInformation()).isEqualTo(procurementInformationBack);

        materialInstock.procurementInformation(null);
        assertThat(materialInstock.getProcurementInformation()).isNull();
    }

    @Test
    void materialInventoryTest() {
        MaterialInstock materialInstock = getMaterialInstockRandomSampleGenerator();
        MaterialInventory materialInventoryBack = getMaterialInventoryRandomSampleGenerator();

        materialInstock.setMaterialInventory(materialInventoryBack);
        assertThat(materialInstock.getMaterialInventory()).isEqualTo(materialInventoryBack);

        materialInstock.materialInventory(null);
        assertThat(materialInstock.getMaterialInventory()).isNull();
    }

    @Test
    void stockLocationTest() {
        MaterialInstock materialInstock = getMaterialInstockRandomSampleGenerator();
        StockLocation stockLocationBack = getStockLocationRandomSampleGenerator();

        materialInstock.setStockLocation(stockLocationBack);
        assertThat(materialInstock.getStockLocation()).isEqualTo(stockLocationBack);

        materialInstock.stockLocation(null);
        assertThat(materialInstock.getStockLocation()).isNull();
    }
}
