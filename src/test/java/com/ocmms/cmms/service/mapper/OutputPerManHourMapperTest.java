package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.OutputPerManHourAsserts.*;
import static com.ocmms.cmms.domain.OutputPerManHourTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OutputPerManHourMapperTest {

    private OutputPerManHourMapper outputPerManHourMapper;

    @BeforeEach
    void setUp() {
        outputPerManHourMapper = new OutputPerManHourMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOutputPerManHourSample1();
        var actual = outputPerManHourMapper.toEntity(outputPerManHourMapper.toDto(expected));
        assertOutputPerManHourAllPropertiesEquals(expected, actual);
    }
}
