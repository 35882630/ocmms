package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AbcIndicatorDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AbcIndicatorDTO.class);
        AbcIndicatorDTO abcIndicatorDTO1 = new AbcIndicatorDTO();
        abcIndicatorDTO1.setId(1L);
        AbcIndicatorDTO abcIndicatorDTO2 = new AbcIndicatorDTO();
        assertThat(abcIndicatorDTO1).isNotEqualTo(abcIndicatorDTO2);
        abcIndicatorDTO2.setId(abcIndicatorDTO1.getId());
        assertThat(abcIndicatorDTO1).isEqualTo(abcIndicatorDTO2);
        abcIndicatorDTO2.setId(2L);
        assertThat(abcIndicatorDTO1).isNotEqualTo(abcIndicatorDTO2);
        abcIndicatorDTO1.setId(null);
        assertThat(abcIndicatorDTO1).isNotEqualTo(abcIndicatorDTO2);
    }
}
