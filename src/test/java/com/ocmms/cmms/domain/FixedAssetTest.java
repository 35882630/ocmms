package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AssetStatusTestSamples.*;
import static com.ocmms.cmms.domain.AssetTypeTestSamples.*;
import static com.ocmms.cmms.domain.CostCenterTestSamples.*;
import static com.ocmms.cmms.domain.CurrencyTestSamples.*;
import static com.ocmms.cmms.domain.FixedAssetTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FixedAssetTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FixedAsset.class);
        FixedAsset fixedAsset1 = getFixedAssetSample1();
        FixedAsset fixedAsset2 = new FixedAsset();
        assertThat(fixedAsset1).isNotEqualTo(fixedAsset2);

        fixedAsset2.setId(fixedAsset1.getId());
        assertThat(fixedAsset1).isEqualTo(fixedAsset2);

        fixedAsset2 = getFixedAssetSample2();
        assertThat(fixedAsset1).isNotEqualTo(fixedAsset2);
    }

    @Test
    void assetStatusTest() {
        FixedAsset fixedAsset = getFixedAssetRandomSampleGenerator();
        AssetStatus assetStatusBack = getAssetStatusRandomSampleGenerator();

        fixedAsset.setAssetStatus(assetStatusBack);
        assertThat(fixedAsset.getAssetStatus()).isEqualTo(assetStatusBack);

        fixedAsset.assetStatus(null);
        assertThat(fixedAsset.getAssetStatus()).isNull();
    }

    @Test
    void assetTypeTest() {
        FixedAsset fixedAsset = getFixedAssetRandomSampleGenerator();
        AssetType assetTypeBack = getAssetTypeRandomSampleGenerator();

        fixedAsset.setAssetType(assetTypeBack);
        assertThat(fixedAsset.getAssetType()).isEqualTo(assetTypeBack);

        fixedAsset.assetType(null);
        assertThat(fixedAsset.getAssetType()).isNull();
    }

    @Test
    void organizationTest() {
        FixedAsset fixedAsset = getFixedAssetRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        fixedAsset.setOrganization(organizationBack);
        assertThat(fixedAsset.getOrganization()).isEqualTo(organizationBack);

        fixedAsset.organization(null);
        assertThat(fixedAsset.getOrganization()).isNull();
    }

    @Test
    void focalPointTest() {
        FixedAsset fixedAsset = getFixedAssetRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        fixedAsset.setFocalPoint(organizationMemberBack);
        assertThat(fixedAsset.getFocalPoint()).isEqualTo(organizationMemberBack);

        fixedAsset.focalPoint(null);
        assertThat(fixedAsset.getFocalPoint()).isNull();
    }

    @Test
    void capitalizedCurrencyTest() {
        FixedAsset fixedAsset = getFixedAssetRandomSampleGenerator();
        Currency currencyBack = getCurrencyRandomSampleGenerator();

        fixedAsset.setCapitalizedCurrency(currencyBack);
        assertThat(fixedAsset.getCapitalizedCurrency()).isEqualTo(currencyBack);

        fixedAsset.capitalizedCurrency(null);
        assertThat(fixedAsset.getCapitalizedCurrency()).isNull();
    }

    @Test
    void costCenterTest() {
        FixedAsset fixedAsset = getFixedAssetRandomSampleGenerator();
        CostCenter costCenterBack = getCostCenterRandomSampleGenerator();

        fixedAsset.setCostCenter(costCenterBack);
        assertThat(fixedAsset.getCostCenter()).isEqualTo(costCenterBack);

        fixedAsset.costCenter(null);
        assertThat(fixedAsset.getCostCenter()).isNull();
    }
}
