package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.FixedAssetAsserts.*;
import static com.ocmms.cmms.domain.FixedAssetTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FixedAssetMapperTest {

    private FixedAssetMapper fixedAssetMapper;

    @BeforeEach
    void setUp() {
        fixedAssetMapper = new FixedAssetMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getFixedAssetSample1();
        var actual = fixedAssetMapper.toEntity(fixedAssetMapper.toDto(expected));
        assertFixedAssetAllPropertiesEquals(expected, actual);
    }
}
