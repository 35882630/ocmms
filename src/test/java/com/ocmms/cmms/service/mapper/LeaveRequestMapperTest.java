package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.LeaveRequestAsserts.*;
import static com.ocmms.cmms.domain.LeaveRequestTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LeaveRequestMapperTest {

    private LeaveRequestMapper leaveRequestMapper;

    @BeforeEach
    void setUp() {
        leaveRequestMapper = new LeaveRequestMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getLeaveRequestSample1();
        var actual = leaveRequestMapper.toEntity(leaveRequestMapper.toDto(expected));
        assertLeaveRequestAllPropertiesEquals(expected, actual);
    }
}
