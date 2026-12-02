package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.IncidentSeverityAsserts.*;
import static com.ocmms.cmms.domain.IncidentSeverityTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class IncidentSeverityMapperTest {

    private IncidentSeverityMapper incidentSeverityMapper;

    @BeforeEach
    void setUp() {
        incidentSeverityMapper = new IncidentSeverityMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getIncidentSeveritySample1();
        var actual = incidentSeverityMapper.toEntity(incidentSeverityMapper.toDto(expected));
        assertIncidentSeverityAllPropertiesEquals(expected, actual);
    }
}
