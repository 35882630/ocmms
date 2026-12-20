package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.CurrencyTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInstockTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInventoryTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static com.ocmms.cmms.domain.ProcurementInformationTestSamples.*;
import static com.ocmms.cmms.domain.PurchaseRequestCategoryTestSamples.*;
import static com.ocmms.cmms.domain.PurchaseRequestPriorityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ProcurementInformationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProcurementInformation.class);
        ProcurementInformation procurementInformation1 = getProcurementInformationSample1();
        ProcurementInformation procurementInformation2 = new ProcurementInformation();
        assertThat(procurementInformation1).isNotEqualTo(procurementInformation2);

        procurementInformation2.setId(procurementInformation1.getId());
        assertThat(procurementInformation1).isEqualTo(procurementInformation2);

        procurementInformation2 = getProcurementInformationSample2();
        assertThat(procurementInformation1).isNotEqualTo(procurementInformation2);
    }

    @Test
    void requesterTest() {
        ProcurementInformation procurementInformation = getProcurementInformationRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        procurementInformation.setRequester(organizationMemberBack);
        assertThat(procurementInformation.getRequester()).isEqualTo(organizationMemberBack);

        procurementInformation.requester(null);
        assertThat(procurementInformation.getRequester()).isNull();
    }

    @Test
    void materialInventoryTest() {
        ProcurementInformation procurementInformation = getProcurementInformationRandomSampleGenerator();
        MaterialInventory materialInventoryBack = getMaterialInventoryRandomSampleGenerator();

        procurementInformation.setMaterialInventory(materialInventoryBack);
        assertThat(procurementInformation.getMaterialInventory()).isEqualTo(materialInventoryBack);

        procurementInformation.materialInventory(null);
        assertThat(procurementInformation.getMaterialInventory()).isNull();
    }

    @Test
    void currencyTest() {
        ProcurementInformation procurementInformation = getProcurementInformationRandomSampleGenerator();
        Currency currencyBack = getCurrencyRandomSampleGenerator();

        procurementInformation.setCurrency(currencyBack);
        assertThat(procurementInformation.getCurrency()).isEqualTo(currencyBack);

        procurementInformation.currency(null);
        assertThat(procurementInformation.getCurrency()).isNull();
    }

    @Test
    void purchaseRequestPriorityTest() {
        ProcurementInformation procurementInformation = getProcurementInformationRandomSampleGenerator();
        PurchaseRequestPriority purchaseRequestPriorityBack = getPurchaseRequestPriorityRandomSampleGenerator();

        procurementInformation.setPurchaseRequestPriority(purchaseRequestPriorityBack);
        assertThat(procurementInformation.getPurchaseRequestPriority()).isEqualTo(purchaseRequestPriorityBack);

        procurementInformation.purchaseRequestPriority(null);
        assertThat(procurementInformation.getPurchaseRequestPriority()).isNull();
    }

    @Test
    void purchaseRequestCategoryTest() {
        ProcurementInformation procurementInformation = getProcurementInformationRandomSampleGenerator();
        PurchaseRequestCategory purchaseRequestCategoryBack = getPurchaseRequestCategoryRandomSampleGenerator();

        procurementInformation.setPurchaseRequestCategory(purchaseRequestCategoryBack);
        assertThat(procurementInformation.getPurchaseRequestCategory()).isEqualTo(purchaseRequestCategoryBack);

        procurementInformation.purchaseRequestCategory(null);
        assertThat(procurementInformation.getPurchaseRequestCategory()).isNull();
    }

    @Test
    void supplierTest() {
        ProcurementInformation procurementInformation = getProcurementInformationRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        procurementInformation.setSupplier(organizationBack);
        assertThat(procurementInformation.getSupplier()).isEqualTo(organizationBack);

        procurementInformation.supplier(null);
        assertThat(procurementInformation.getSupplier()).isNull();
    }

    @Test
    void materialInstockTest() {
        ProcurementInformation procurementInformation = getProcurementInformationRandomSampleGenerator();
        MaterialInstock materialInstockBack = getMaterialInstockRandomSampleGenerator();

        procurementInformation.addMaterialInstock(materialInstockBack);
        assertThat(procurementInformation.getMaterialInstocks()).containsOnly(materialInstockBack);
        assertThat(materialInstockBack.getProcurementInformation()).isEqualTo(procurementInformation);

        procurementInformation.removeMaterialInstock(materialInstockBack);
        assertThat(procurementInformation.getMaterialInstocks()).doesNotContain(materialInstockBack);
        assertThat(materialInstockBack.getProcurementInformation()).isNull();

        procurementInformation.materialInstocks(new HashSet<>(Set.of(materialInstockBack)));
        assertThat(procurementInformation.getMaterialInstocks()).containsOnly(materialInstockBack);
        assertThat(materialInstockBack.getProcurementInformation()).isEqualTo(procurementInformation);

        procurementInformation.setMaterialInstocks(new HashSet<>());
        assertThat(procurementInformation.getMaterialInstocks()).doesNotContain(materialInstockBack);
        assertThat(materialInstockBack.getProcurementInformation()).isNull();
    }
}
