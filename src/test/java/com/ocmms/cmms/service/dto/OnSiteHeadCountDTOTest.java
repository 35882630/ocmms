package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OnSiteHeadCountDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OnSiteHeadCountDTO.class);
        OnSiteHeadCountDTO onSiteHeadCountDTO1 = new OnSiteHeadCountDTO();
        onSiteHeadCountDTO1.setId(1L);
        OnSiteHeadCountDTO onSiteHeadCountDTO2 = new OnSiteHeadCountDTO();
        assertThat(onSiteHeadCountDTO1).isNotEqualTo(onSiteHeadCountDTO2);
        onSiteHeadCountDTO2.setId(onSiteHeadCountDTO1.getId());
        assertThat(onSiteHeadCountDTO1).isEqualTo(onSiteHeadCountDTO2);
        onSiteHeadCountDTO2.setId(2L);
        assertThat(onSiteHeadCountDTO1).isNotEqualTo(onSiteHeadCountDTO2);
        onSiteHeadCountDTO1.setId(null);
        assertThat(onSiteHeadCountDTO1).isNotEqualTo(onSiteHeadCountDTO2);
    }
}
