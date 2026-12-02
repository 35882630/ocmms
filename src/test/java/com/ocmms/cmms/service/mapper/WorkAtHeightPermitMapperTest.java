package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WorkAtHeightPermitAsserts.*;
import static com.ocmms.cmms.domain.WorkAtHeightPermitTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkAtHeightPermitMapperTest {

    private WorkAtHeightPermitMapper workAtHeightPermitMapper;

    @BeforeEach
    void setUp() {
        workAtHeightPermitMapper = new WorkAtHeightPermitMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkAtHeightPermitSample1();
        var actual = workAtHeightPermitMapper.toEntity(workAtHeightPermitMapper.toDto(expected));
        assertWorkAtHeightPermitAllPropertiesEquals(expected, actual);
    }
}
