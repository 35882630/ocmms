package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OnSiteHeadCountTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OnSiteHeadCountTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OnSiteHeadCount.class);
        OnSiteHeadCount onSiteHeadCount1 = getOnSiteHeadCountSample1();
        OnSiteHeadCount onSiteHeadCount2 = new OnSiteHeadCount();
        assertThat(onSiteHeadCount1).isNotEqualTo(onSiteHeadCount2);

        onSiteHeadCount2.setId(onSiteHeadCount1.getId());
        assertThat(onSiteHeadCount1).isEqualTo(onSiteHeadCount2);

        onSiteHeadCount2 = getOnSiteHeadCountSample2();
        assertThat(onSiteHeadCount1).isNotEqualTo(onSiteHeadCount2);
    }
}
