package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProductionShiftScheduleAsserts.*;
import static com.ocmms.cmms.domain.ProductionShiftScheduleTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductionShiftScheduleMapperTest {

    private ProductionShiftScheduleMapper productionShiftScheduleMapper;

    @BeforeEach
    void setUp() {
        productionShiftScheduleMapper = new ProductionShiftScheduleMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProductionShiftScheduleSample1();
        var actual = productionShiftScheduleMapper.toEntity(productionShiftScheduleMapper.toDto(expected));
        assertProductionShiftScheduleAllPropertiesEquals(expected, actual);
    }
}
