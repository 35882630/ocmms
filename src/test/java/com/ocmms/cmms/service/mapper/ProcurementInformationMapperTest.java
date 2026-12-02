package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProcurementInformationAsserts.*;
import static com.ocmms.cmms.domain.ProcurementInformationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProcurementInformationMapperTest {

    private ProcurementInformationMapper procurementInformationMapper;

    @BeforeEach
    void setUp() {
        procurementInformationMapper = new ProcurementInformationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProcurementInformationSample1();
        var actual = procurementInformationMapper.toEntity(procurementInformationMapper.toDto(expected));
        assertProcurementInformationAllPropertiesEquals(expected, actual);
    }
}
