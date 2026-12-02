package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.CostCenterTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CostCenterTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CostCenter.class);
        CostCenter costCenter1 = getCostCenterSample1();
        CostCenter costCenter2 = new CostCenter();
        assertThat(costCenter1).isNotEqualTo(costCenter2);

        costCenter2.setId(costCenter1.getId());
        assertThat(costCenter1).isEqualTo(costCenter2);

        costCenter2 = getCostCenterSample2();
        assertThat(costCenter1).isNotEqualTo(costCenter2);
    }

    @Test
    void organizationTest() {
        CostCenter costCenter = getCostCenterRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        costCenter.setOrganization(organizationBack);
        assertThat(costCenter.getOrganization()).isEqualTo(organizationBack);

        costCenter.organization(null);
        assertThat(costCenter.getOrganization()).isNull();
    }
}
