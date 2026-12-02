package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.IncidentTypeAsserts.*;
import static com.ocmms.cmms.domain.IncidentTypeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class IncidentTypeMapperTest {

    private IncidentTypeMapper incidentTypeMapper;

    @BeforeEach
    void setUp() {
        incidentTypeMapper = new IncidentTypeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getIncidentTypeSample1();
        var actual = incidentTypeMapper.toEntity(incidentTypeMapper.toDto(expected));
        assertIncidentTypeAllPropertiesEquals(expected, actual);
    }
}
