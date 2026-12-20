package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.VisitorRegistrationAsserts.*;
import static com.ocmms.cmms.domain.VisitorRegistrationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class VisitorRegistrationMapperTest {

    private VisitorRegistrationMapper visitorRegistrationMapper;

    @BeforeEach
    void setUp() {
        visitorRegistrationMapper = new VisitorRegistrationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getVisitorRegistrationSample1();
        var actual = visitorRegistrationMapper.toEntity(visitorRegistrationMapper.toDto(expected));
        assertVisitorRegistrationAllPropertiesEquals(expected, actual);
    }
}
