package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.IncidentCategoryAsserts.*;
import static com.ocmms.cmms.domain.IncidentCategoryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class IncidentCategoryMapperTest {

    private IncidentCategoryMapper incidentCategoryMapper;

    @BeforeEach
    void setUp() {
        incidentCategoryMapper = new IncidentCategoryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getIncidentCategorySample1();
        var actual = incidentCategoryMapper.toEntity(incidentCategoryMapper.toDto(expected));
        assertIncidentCategoryAllPropertiesEquals(expected, actual);
    }
}
