package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProductLabelTemplateAsserts.*;
import static com.ocmms.cmms.domain.ProductLabelTemplateTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductLabelTemplateMapperTest {

    private ProductLabelTemplateMapper productLabelTemplateMapper;

    @BeforeEach
    void setUp() {
        productLabelTemplateMapper = new ProductLabelTemplateMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProductLabelTemplateSample1();
        var actual = productLabelTemplateMapper.toEntity(productLabelTemplateMapper.toDto(expected));
        assertProductLabelTemplateAllPropertiesEquals(expected, actual);
    }
}
