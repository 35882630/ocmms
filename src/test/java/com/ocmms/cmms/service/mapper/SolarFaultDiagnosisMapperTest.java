package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.SolarFaultDiagnosisAsserts.*;
import static com.ocmms.cmms.domain.SolarFaultDiagnosisTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SolarFaultDiagnosisMapperTest {

    private SolarFaultDiagnosisMapper solarFaultDiagnosisMapper;

    @BeforeEach
    void setUp() {
        solarFaultDiagnosisMapper = new SolarFaultDiagnosisMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSolarFaultDiagnosisSample1();
        var actual = solarFaultDiagnosisMapper.toEntity(solarFaultDiagnosisMapper.toDto(expected));
        assertSolarFaultDiagnosisAllPropertiesEquals(expected, actual);
    }
}
