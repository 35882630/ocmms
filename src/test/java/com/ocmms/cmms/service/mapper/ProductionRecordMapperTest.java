package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProductionRecordAsserts.*;
import static com.ocmms.cmms.domain.ProductionRecordTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductionRecordMapperTest {

    private ProductionRecordMapper productionRecordMapper;

    @BeforeEach
    void setUp() {
        productionRecordMapper = new ProductionRecordMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProductionRecordSample1();
        var actual = productionRecordMapper.toEntity(productionRecordMapper.toDto(expected));
        assertProductionRecordAllPropertiesEquals(expected, actual);
    }
}
