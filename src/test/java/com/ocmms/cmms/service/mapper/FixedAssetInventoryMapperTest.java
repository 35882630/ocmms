package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.FixedAssetInventoryAsserts.*;
import static com.ocmms.cmms.domain.FixedAssetInventoryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FixedAssetInventoryMapperTest {

    private FixedAssetInventoryMapper fixedAssetInventoryMapper;

    @BeforeEach
    void setUp() {
        fixedAssetInventoryMapper = new FixedAssetInventoryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getFixedAssetInventorySample1();
        var actual = fixedAssetInventoryMapper.toEntity(fixedAssetInventoryMapper.toDto(expected));
        assertFixedAssetInventoryAllPropertiesEquals(expected, actual);
    }
}
