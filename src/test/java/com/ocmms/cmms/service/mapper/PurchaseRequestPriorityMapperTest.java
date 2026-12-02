package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.PurchaseRequestPriorityAsserts.*;
import static com.ocmms.cmms.domain.PurchaseRequestPriorityTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PurchaseRequestPriorityMapperTest {

    private PurchaseRequestPriorityMapper purchaseRequestPriorityMapper;

    @BeforeEach
    void setUp() {
        purchaseRequestPriorityMapper = new PurchaseRequestPriorityMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPurchaseRequestPrioritySample1();
        var actual = purchaseRequestPriorityMapper.toEntity(purchaseRequestPriorityMapper.toDto(expected));
        assertPurchaseRequestPriorityAllPropertiesEquals(expected, actual);
    }
}
