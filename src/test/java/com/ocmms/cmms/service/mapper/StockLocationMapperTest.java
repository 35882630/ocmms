package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.StockLocationAsserts.*;
import static com.ocmms.cmms.domain.StockLocationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StockLocationMapperTest {

    private StockLocationMapper stockLocationMapper;

    @BeforeEach
    void setUp() {
        stockLocationMapper = new StockLocationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getStockLocationSample1();
        var actual = stockLocationMapper.toEntity(stockLocationMapper.toDto(expected));
        assertStockLocationAllPropertiesEquals(expected, actual);
    }
}
