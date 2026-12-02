package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WorkPermitAsserts.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkPermitMapperTest {

    private WorkPermitMapper workPermitMapper;

    @BeforeEach
    void setUp() {
        workPermitMapper = new WorkPermitMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkPermitSample1();
        var actual = workPermitMapper.toEntity(workPermitMapper.toDto(expected));
        assertWorkPermitAllPropertiesEquals(expected, actual);
    }
}
