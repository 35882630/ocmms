package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OtDeviceDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OtDeviceDTO.class);
        OtDeviceDTO otDeviceDTO1 = new OtDeviceDTO();
        otDeviceDTO1.setId(1L);
        OtDeviceDTO otDeviceDTO2 = new OtDeviceDTO();
        assertThat(otDeviceDTO1).isNotEqualTo(otDeviceDTO2);
        otDeviceDTO2.setId(otDeviceDTO1.getId());
        assertThat(otDeviceDTO1).isEqualTo(otDeviceDTO2);
        otDeviceDTO2.setId(2L);
        assertThat(otDeviceDTO1).isNotEqualTo(otDeviceDTO2);
        otDeviceDTO1.setId(null);
        assertThat(otDeviceDTO1).isNotEqualTo(otDeviceDTO2);
    }
}
