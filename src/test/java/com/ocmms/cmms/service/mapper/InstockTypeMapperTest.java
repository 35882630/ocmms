package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.InstockTypeAsserts.*;
import static com.ocmms.cmms.domain.InstockTypeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InstockTypeMapperTest {

    private InstockTypeMapper instockTypeMapper;

    @BeforeEach
    void setUp() {
        instockTypeMapper = new InstockTypeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getInstockTypeSample1();
        var actual = instockTypeMapper.toEntity(instockTypeMapper.toDto(expected));
        assertInstockTypeAllPropertiesEquals(expected, actual);
    }
}
