package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.AssetStatusAsserts.*;
import static com.ocmms.cmms.domain.AssetStatusTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AssetStatusMapperTest {

    private AssetStatusMapper assetStatusMapper;

    @BeforeEach
    void setUp() {
        assetStatusMapper = new AssetStatusMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAssetStatusSample1();
        var actual = assetStatusMapper.toEntity(assetStatusMapper.toDto(expected));
        assertAssetStatusAllPropertiesEquals(expected, actual);
    }
}
