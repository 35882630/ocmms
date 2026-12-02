package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ElectricalWorkPermitAsserts.*;
import static com.ocmms.cmms.domain.ElectricalWorkPermitTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ElectricalWorkPermitMapperTest {

    private ElectricalWorkPermitMapper electricalWorkPermitMapper;

    @BeforeEach
    void setUp() {
        electricalWorkPermitMapper = new ElectricalWorkPermitMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getElectricalWorkPermitSample1();
        var actual = electricalWorkPermitMapper.toEntity(electricalWorkPermitMapper.toDto(expected));
        assertElectricalWorkPermitAllPropertiesEquals(expected, actual);
    }
}
