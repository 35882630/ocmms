package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static com.ocmms.cmms.domain.ProductLabelTemplateTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductLabelTemplateTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductLabelTemplate.class);
        ProductLabelTemplate productLabelTemplate1 = getProductLabelTemplateSample1();
        ProductLabelTemplate productLabelTemplate2 = new ProductLabelTemplate();
        assertThat(productLabelTemplate1).isNotEqualTo(productLabelTemplate2);

        productLabelTemplate2.setId(productLabelTemplate1.getId());
        assertThat(productLabelTemplate1).isEqualTo(productLabelTemplate2);

        productLabelTemplate2 = getProductLabelTemplateSample2();
        assertThat(productLabelTemplate1).isNotEqualTo(productLabelTemplate2);
    }

    @Test
    void developedByTest() {
        ProductLabelTemplate productLabelTemplate = getProductLabelTemplateRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        productLabelTemplate.setDevelopedBy(organizationMemberBack);
        assertThat(productLabelTemplate.getDevelopedBy()).isEqualTo(organizationMemberBack);

        productLabelTemplate.developedBy(null);
        assertThat(productLabelTemplate.getDevelopedBy()).isNull();
    }

    @Test
    void approvedByTest() {
        ProductLabelTemplate productLabelTemplate = getProductLabelTemplateRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        productLabelTemplate.setApprovedBy(organizationMemberBack);
        assertThat(productLabelTemplate.getApprovedBy()).isEqualTo(organizationMemberBack);

        productLabelTemplate.approvedBy(null);
        assertThat(productLabelTemplate.getApprovedBy()).isNull();
    }

    @Test
    void organizationTest() {
        ProductLabelTemplate productLabelTemplate = getProductLabelTemplateRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        productLabelTemplate.setOrganization(organizationBack);
        assertThat(productLabelTemplate.getOrganization()).isEqualTo(organizationBack);

        productLabelTemplate.organization(null);
        assertThat(productLabelTemplate.getOrganization()).isNull();
    }
}
