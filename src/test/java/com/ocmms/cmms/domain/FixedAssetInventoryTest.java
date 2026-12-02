package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.FixedAssetInventoryTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FixedAssetInventoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FixedAssetInventory.class);
        FixedAssetInventory fixedAssetInventory1 = getFixedAssetInventorySample1();
        FixedAssetInventory fixedAssetInventory2 = new FixedAssetInventory();
        assertThat(fixedAssetInventory1).isNotEqualTo(fixedAssetInventory2);

        fixedAssetInventory2.setId(fixedAssetInventory1.getId());
        assertThat(fixedAssetInventory1).isEqualTo(fixedAssetInventory2);

        fixedAssetInventory2 = getFixedAssetInventorySample2();
        assertThat(fixedAssetInventory1).isNotEqualTo(fixedAssetInventory2);
    }

    @Test
    void coordinatorTest() {
        FixedAssetInventory fixedAssetInventory = getFixedAssetInventoryRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        fixedAssetInventory.setCoordinator(organizationMemberBack);
        assertThat(fixedAssetInventory.getCoordinator()).isEqualTo(organizationMemberBack);

        fixedAssetInventory.coordinator(null);
        assertThat(fixedAssetInventory.getCoordinator()).isNull();
    }

    @Test
    void approvedByTest() {
        FixedAssetInventory fixedAssetInventory = getFixedAssetInventoryRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        fixedAssetInventory.setApprovedBy(organizationMemberBack);
        assertThat(fixedAssetInventory.getApprovedBy()).isEqualTo(organizationMemberBack);

        fixedAssetInventory.approvedBy(null);
        assertThat(fixedAssetInventory.getApprovedBy()).isNull();
    }
}
