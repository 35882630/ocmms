package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EffectiveCapabilityDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EffectiveCapabilityDTO.class);
        EffectiveCapabilityDTO effectiveCapabilityDTO1 = new EffectiveCapabilityDTO();
        effectiveCapabilityDTO1.setId(1L);
        EffectiveCapabilityDTO effectiveCapabilityDTO2 = new EffectiveCapabilityDTO();
        assertThat(effectiveCapabilityDTO1).isNotEqualTo(effectiveCapabilityDTO2);
        effectiveCapabilityDTO2.setId(effectiveCapabilityDTO1.getId());
        assertThat(effectiveCapabilityDTO1).isEqualTo(effectiveCapabilityDTO2);
        effectiveCapabilityDTO2.setId(2L);
        assertThat(effectiveCapabilityDTO1).isNotEqualTo(effectiveCapabilityDTO2);
        effectiveCapabilityDTO1.setId(null);
        assertThat(effectiveCapabilityDTO1).isNotEqualTo(effectiveCapabilityDTO2);
    }
}
