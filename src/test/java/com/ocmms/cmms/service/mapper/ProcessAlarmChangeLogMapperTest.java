package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProcessAlarmChangeLogAsserts.*;
import static com.ocmms.cmms.domain.ProcessAlarmChangeLogTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProcessAlarmChangeLogMapperTest {

    private ProcessAlarmChangeLogMapper processAlarmChangeLogMapper;

    @BeforeEach
    void setUp() {
        processAlarmChangeLogMapper = new ProcessAlarmChangeLogMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProcessAlarmChangeLogSample1();
        var actual = processAlarmChangeLogMapper.toEntity(processAlarmChangeLogMapper.toDto(expected));
        assertProcessAlarmChangeLogAllPropertiesEquals(expected, actual);
    }
}
