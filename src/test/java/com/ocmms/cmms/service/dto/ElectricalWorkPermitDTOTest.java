package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ElectricalWorkPermitDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ElectricalWorkPermitDTO.class);
        ElectricalWorkPermitDTO electricalWorkPermitDTO1 = new ElectricalWorkPermitDTO();
        electricalWorkPermitDTO1.setId(1L);
        ElectricalWorkPermitDTO electricalWorkPermitDTO2 = new ElectricalWorkPermitDTO();
        assertThat(electricalWorkPermitDTO1).isNotEqualTo(electricalWorkPermitDTO2);
        electricalWorkPermitDTO2.setId(electricalWorkPermitDTO1.getId());
        assertThat(electricalWorkPermitDTO1).isEqualTo(electricalWorkPermitDTO2);
        electricalWorkPermitDTO2.setId(2L);
        assertThat(electricalWorkPermitDTO1).isNotEqualTo(electricalWorkPermitDTO2);
        electricalWorkPermitDTO1.setId(null);
        assertThat(electricalWorkPermitDTO1).isNotEqualTo(electricalWorkPermitDTO2);
    }
}
