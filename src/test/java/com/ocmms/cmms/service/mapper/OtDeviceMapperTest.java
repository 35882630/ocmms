package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.OtDeviceAsserts.*;
import static com.ocmms.cmms.domain.OtDeviceTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OtDeviceMapperTest {

    private OtDeviceMapper otDeviceMapper;

    @BeforeEach
    void setUp() {
        otDeviceMapper = new OtDeviceMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOtDeviceSample1();
        var actual = otDeviceMapper.toEntity(otDeviceMapper.toDto(expected));
        assertOtDeviceAllPropertiesEquals(expected, actual);
    }
}
