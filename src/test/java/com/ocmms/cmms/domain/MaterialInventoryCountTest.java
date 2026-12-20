package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialInventoryCountTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialInventoryCountTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialInventoryCount.class);
        MaterialInventoryCount materialInventoryCount1 = getMaterialInventoryCountSample1();
        MaterialInventoryCount materialInventoryCount2 = new MaterialInventoryCount();
        assertThat(materialInventoryCount1).isNotEqualTo(materialInventoryCount2);

        materialInventoryCount2.setId(materialInventoryCount1.getId());
        assertThat(materialInventoryCount1).isEqualTo(materialInventoryCount2);

        materialInventoryCount2 = getMaterialInventoryCountSample2();
        assertThat(materialInventoryCount1).isNotEqualTo(materialInventoryCount2);
    }

    @Test
    void coordinatorTest() {
        MaterialInventoryCount materialInventoryCount = getMaterialInventoryCountRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        materialInventoryCount.setCoordinator(organizationMemberBack);
        assertThat(materialInventoryCount.getCoordinator()).isEqualTo(organizationMemberBack);

        materialInventoryCount.coordinator(null);
        assertThat(materialInventoryCount.getCoordinator()).isNull();
    }

    @Test
    void approvedByTest() {
        MaterialInventoryCount materialInventoryCount = getMaterialInventoryCountRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        materialInventoryCount.setApprovedBy(organizationMemberBack);
        assertThat(materialInventoryCount.getApprovedBy()).isEqualTo(organizationMemberBack);

        materialInventoryCount.approvedBy(null);
        assertThat(materialInventoryCount.getApprovedBy()).isNull();
    }
}
