package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.FunctionalLocationAsserts.*;
import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FunctionalLocationMapperTest {

    private FunctionalLocationMapper functionalLocationMapper;

    @BeforeEach
    void setUp() {
        functionalLocationMapper = new FunctionalLocationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getFunctionalLocationSample1();
        var actual = functionalLocationMapper.toEntity(functionalLocationMapper.toDto(expected));
        assertFunctionalLocationAllPropertiesEquals(expected, actual);
    }
}
