package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.PurchaseRequestCategoryAsserts.*;
import static com.ocmms.cmms.domain.PurchaseRequestCategoryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PurchaseRequestCategoryMapperTest {

    private PurchaseRequestCategoryMapper purchaseRequestCategoryMapper;

    @BeforeEach
    void setUp() {
        purchaseRequestCategoryMapper = new PurchaseRequestCategoryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPurchaseRequestCategorySample1();
        var actual = purchaseRequestCategoryMapper.toEntity(purchaseRequestCategoryMapper.toDto(expected));
        assertPurchaseRequestCategoryAllPropertiesEquals(expected, actual);
    }
}
