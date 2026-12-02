package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProcessAlarmDefinitionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProcessAlarmDefinitionDTO.class);
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO1 = new ProcessAlarmDefinitionDTO();
        processAlarmDefinitionDTO1.setId(1L);
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO2 = new ProcessAlarmDefinitionDTO();
        assertThat(processAlarmDefinitionDTO1).isNotEqualTo(processAlarmDefinitionDTO2);
        processAlarmDefinitionDTO2.setId(processAlarmDefinitionDTO1.getId());
        assertThat(processAlarmDefinitionDTO1).isEqualTo(processAlarmDefinitionDTO2);
        processAlarmDefinitionDTO2.setId(2L);
        assertThat(processAlarmDefinitionDTO1).isNotEqualTo(processAlarmDefinitionDTO2);
        processAlarmDefinitionDTO1.setId(null);
        assertThat(processAlarmDefinitionDTO1).isNotEqualTo(processAlarmDefinitionDTO2);
    }
}
