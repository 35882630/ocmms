package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.AttendanceRecordAsserts.*;
import static com.ocmms.cmms.domain.AttendanceRecordTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AttendanceRecordMapperTest {

    private AttendanceRecordMapper attendanceRecordMapper;

    @BeforeEach
    void setUp() {
        attendanceRecordMapper = new AttendanceRecordMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAttendanceRecordSample1();
        var actual = attendanceRecordMapper.toEntity(attendanceRecordMapper.toDto(expected));
        assertAttendanceRecordAllPropertiesEquals(expected, actual);
    }
}
