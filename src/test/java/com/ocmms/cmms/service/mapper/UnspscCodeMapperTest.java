package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.UnspscCodeAsserts.*;
import static com.ocmms.cmms.domain.UnspscCodeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UnspscCodeMapperTest {

    private UnspscCodeMapper unspscCodeMapper;

    @BeforeEach
    void setUp() {
        unspscCodeMapper = new UnspscCodeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getUnspscCodeSample1();
        var actual = unspscCodeMapper.toEntity(unspscCodeMapper.toDto(expected));
        assertUnspscCodeAllPropertiesEquals(expected, actual);
    }
}
