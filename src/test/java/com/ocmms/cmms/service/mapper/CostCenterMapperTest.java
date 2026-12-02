package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.CostCenterAsserts.*;
import static com.ocmms.cmms.domain.CostCenterTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CostCenterMapperTest {

    private CostCenterMapper costCenterMapper;

    @BeforeEach
    void setUp() {
        costCenterMapper = new CostCenterMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCostCenterSample1();
        var actual = costCenterMapper.toEntity(costCenterMapper.toDto(expected));
        assertCostCenterAllPropertiesEquals(expected, actual);
    }
}
