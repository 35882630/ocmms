package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UtilityMeterDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(UtilityMeterDTO.class);
        UtilityMeterDTO utilityMeterDTO1 = new UtilityMeterDTO();
        utilityMeterDTO1.setId(1L);
        UtilityMeterDTO utilityMeterDTO2 = new UtilityMeterDTO();
        assertThat(utilityMeterDTO1).isNotEqualTo(utilityMeterDTO2);
        utilityMeterDTO2.setId(utilityMeterDTO1.getId());
        assertThat(utilityMeterDTO1).isEqualTo(utilityMeterDTO2);
        utilityMeterDTO2.setId(2L);
        assertThat(utilityMeterDTO1).isNotEqualTo(utilityMeterDTO2);
        utilityMeterDTO1.setId(null);
        assertThat(utilityMeterDTO1).isNotEqualTo(utilityMeterDTO2);
    }
}
