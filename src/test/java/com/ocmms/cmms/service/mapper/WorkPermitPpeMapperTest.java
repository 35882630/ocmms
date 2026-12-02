package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WorkPermitPpeAsserts.*;
import static com.ocmms.cmms.domain.WorkPermitPpeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkPermitPpeMapperTest {

    private WorkPermitPpeMapper workPermitPpeMapper;

    @BeforeEach
    void setUp() {
        workPermitPpeMapper = new WorkPermitPpeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkPermitPpeSample1();
        var actual = workPermitPpeMapper.toEntity(workPermitPpeMapper.toDto(expected));
        assertWorkPermitPpeAllPropertiesEquals(expected, actual);
    }
}
