package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static com.ocmms.cmms.domain.ProcessOrderTestSamples.*;
import static com.ocmms.cmms.domain.ProductLabelTemplateTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProcessOrderTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProcessOrder.class);
        ProcessOrder processOrder1 = getProcessOrderSample1();
        ProcessOrder processOrder2 = new ProcessOrder();
        assertThat(processOrder1).isNotEqualTo(processOrder2);

        processOrder2.setId(processOrder1.getId());
        assertThat(processOrder1).isEqualTo(processOrder2);

        processOrder2 = getProcessOrderSample2();
        assertThat(processOrder1).isNotEqualTo(processOrder2);
    }

    @Test
    void unitOfMeasureTest() {
        ProcessOrder processOrder = getProcessOrderRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        processOrder.setUnitOfMeasure(unitOfMeasureBack);
        assertThat(processOrder.getUnitOfMeasure()).isEqualTo(unitOfMeasureBack);

        processOrder.unitOfMeasure(null);
        assertThat(processOrder.getUnitOfMeasure()).isNull();
    }

    @Test
    void customerTest() {
        ProcessOrder processOrder = getProcessOrderRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        processOrder.setCustomer(organizationBack);
        assertThat(processOrder.getCustomer()).isEqualTo(organizationBack);

        processOrder.customer(null);
        assertThat(processOrder.getCustomer()).isNull();
    }

    @Test
    void productLabelTemplateTest() {
        ProcessOrder processOrder = getProcessOrderRandomSampleGenerator();
        ProductLabelTemplate productLabelTemplateBack = getProductLabelTemplateRandomSampleGenerator();

        processOrder.setProductLabelTemplate(productLabelTemplateBack);
        assertThat(processOrder.getProductLabelTemplate()).isEqualTo(productLabelTemplateBack);

        processOrder.productLabelTemplate(null);
        assertThat(processOrder.getProductLabelTemplate()).isNull();
    }
}
