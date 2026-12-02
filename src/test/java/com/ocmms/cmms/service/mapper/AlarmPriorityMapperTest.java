package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.AlarmPriorityAsserts.*;
import static com.ocmms.cmms.domain.AlarmPriorityTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AlarmPriorityMapperTest {

    private AlarmPriorityMapper alarmPriorityMapper;

    @BeforeEach
    void setUp() {
        alarmPriorityMapper = new AlarmPriorityMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAlarmPrioritySample1();
        var actual = alarmPriorityMapper.toEntity(alarmPriorityMapper.toDto(expected));
        assertAlarmPriorityAllPropertiesEquals(expected, actual);
    }
}
