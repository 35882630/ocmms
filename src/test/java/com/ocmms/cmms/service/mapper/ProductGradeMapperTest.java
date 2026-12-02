package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProductGradeAsserts.*;
import static com.ocmms.cmms.domain.ProductGradeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductGradeMapperTest {

    private ProductGradeMapper productGradeMapper;

    @BeforeEach
    void setUp() {
        productGradeMapper = new ProductGradeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProductGradeSample1();
        var actual = productGradeMapper.toEntity(productGradeMapper.toDto(expected));
        assertProductGradeAllPropertiesEquals(expected, actual);
    }
}
