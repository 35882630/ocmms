package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.TotalFinishedGoodsAsserts.*;
import static com.ocmms.cmms.domain.TotalFinishedGoodsTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TotalFinishedGoodsMapperTest {

    private TotalFinishedGoodsMapper totalFinishedGoodsMapper;

    @BeforeEach
    void setUp() {
        totalFinishedGoodsMapper = new TotalFinishedGoodsMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTotalFinishedGoodsSample1();
        var actual = totalFinishedGoodsMapper.toEntity(totalFinishedGoodsMapper.toDto(expected));
        assertTotalFinishedGoodsAllPropertiesEquals(expected, actual);
    }
}
