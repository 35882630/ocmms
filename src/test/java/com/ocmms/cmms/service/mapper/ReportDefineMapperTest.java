package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ReportDefineAsserts.*;
import static com.ocmms.cmms.domain.ReportDefineTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReportDefineMapperTest {

    private ReportDefineMapper reportDefineMapper;

    @BeforeEach
    void setUp() {
        reportDefineMapper = new ReportDefineMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getReportDefineSample1();
        var actual = reportDefineMapper.toEntity(reportDefineMapper.toDto(expected));
        assertReportDefineAllPropertiesEquals(expected, actual);
    }
}
