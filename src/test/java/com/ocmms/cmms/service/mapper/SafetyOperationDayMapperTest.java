package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.SafetyOperationDayAsserts.*;
import static com.ocmms.cmms.domain.SafetyOperationDayTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SafetyOperationDayMapperTest {

    private SafetyOperationDayMapper safetyOperationDayMapper;

    @BeforeEach
    void setUp() {
        safetyOperationDayMapper = new SafetyOperationDayMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSafetyOperationDaySample1();
        var actual = safetyOperationDayMapper.toEntity(safetyOperationDayMapper.toDto(expected));
        assertSafetyOperationDayAllPropertiesEquals(expected, actual);
    }
}
