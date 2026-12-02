package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UnspscCodeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(UnspscCodeDTO.class);
        UnspscCodeDTO unspscCodeDTO1 = new UnspscCodeDTO();
        unspscCodeDTO1.setId(1L);
        UnspscCodeDTO unspscCodeDTO2 = new UnspscCodeDTO();
        assertThat(unspscCodeDTO1).isNotEqualTo(unspscCodeDTO2);
        unspscCodeDTO2.setId(unspscCodeDTO1.getId());
        assertThat(unspscCodeDTO1).isEqualTo(unspscCodeDTO2);
        unspscCodeDTO2.setId(2L);
        assertThat(unspscCodeDTO1).isNotEqualTo(unspscCodeDTO2);
        unspscCodeDTO1.setId(null);
        assertThat(unspscCodeDTO1).isNotEqualTo(unspscCodeDTO2);
    }
}
