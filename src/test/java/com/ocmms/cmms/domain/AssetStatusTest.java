package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AssetStatusTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AssetStatusTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AssetStatus.class);
        AssetStatus assetStatus1 = getAssetStatusSample1();
        AssetStatus assetStatus2 = new AssetStatus();
        assertThat(assetStatus1).isNotEqualTo(assetStatus2);

        assetStatus2.setId(assetStatus1.getId());
        assertThat(assetStatus1).isEqualTo(assetStatus2);

        assetStatus2 = getAssetStatusSample2();
        assertThat(assetStatus1).isNotEqualTo(assetStatus2);
    }
}
