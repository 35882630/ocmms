package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProcessAlarmDefinitionAsserts.*;
import static com.ocmms.cmms.domain.ProcessAlarmDefinitionTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProcessAlarmDefinitionMapperTest {

    private ProcessAlarmDefinitionMapper processAlarmDefinitionMapper;

    @BeforeEach
    void setUp() {
        processAlarmDefinitionMapper = new ProcessAlarmDefinitionMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProcessAlarmDefinitionSample1();
        var actual = processAlarmDefinitionMapper.toEntity(processAlarmDefinitionMapper.toDto(expected));
        assertProcessAlarmDefinitionAllPropertiesEquals(expected, actual);
    }
}
