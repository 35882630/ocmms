package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.FixedAssetInventoryItemAsserts.*;
import static com.ocmms.cmms.domain.FixedAssetInventoryItemTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FixedAssetInventoryItemMapperTest {

    private FixedAssetInventoryItemMapper fixedAssetInventoryItemMapper;

    @BeforeEach
    void setUp() {
        fixedAssetInventoryItemMapper = new FixedAssetInventoryItemMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getFixedAssetInventoryItemSample1();
        var actual = fixedAssetInventoryItemMapper.toEntity(fixedAssetInventoryItemMapper.toDto(expected));
        assertFixedAssetInventoryItemAllPropertiesEquals(expected, actual);
    }
}
