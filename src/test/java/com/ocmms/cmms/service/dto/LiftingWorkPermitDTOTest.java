package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LiftingWorkPermitDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LiftingWorkPermitDTO.class);
        LiftingWorkPermitDTO liftingWorkPermitDTO1 = new LiftingWorkPermitDTO();
        liftingWorkPermitDTO1.setId(1L);
        LiftingWorkPermitDTO liftingWorkPermitDTO2 = new LiftingWorkPermitDTO();
        assertThat(liftingWorkPermitDTO1).isNotEqualTo(liftingWorkPermitDTO2);
        liftingWorkPermitDTO2.setId(liftingWorkPermitDTO1.getId());
        assertThat(liftingWorkPermitDTO1).isEqualTo(liftingWorkPermitDTO2);
        liftingWorkPermitDTO2.setId(2L);
        assertThat(liftingWorkPermitDTO1).isNotEqualTo(liftingWorkPermitDTO2);
        liftingWorkPermitDTO1.setId(null);
        assertThat(liftingWorkPermitDTO1).isNotEqualTo(liftingWorkPermitDTO2);
    }
}
