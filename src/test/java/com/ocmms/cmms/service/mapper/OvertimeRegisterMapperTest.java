package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.OvertimeRegisterAsserts.*;
import static com.ocmms.cmms.domain.OvertimeRegisterTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OvertimeRegisterMapperTest {

    private OvertimeRegisterMapper overtimeRegisterMapper;

    @BeforeEach
    void setUp() {
        overtimeRegisterMapper = new OvertimeRegisterMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOvertimeRegisterSample1();
        var actual = overtimeRegisterMapper.toEntity(overtimeRegisterMapper.toDto(expected));
        assertOvertimeRegisterAllPropertiesEquals(expected, actual);
    }
}
