package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.CustomerVoiceAsserts.*;
import static com.ocmms.cmms.domain.CustomerVoiceTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CustomerVoiceMapperTest {

    private CustomerVoiceMapper customerVoiceMapper;

    @BeforeEach
    void setUp() {
        customerVoiceMapper = new CustomerVoiceMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCustomerVoiceSample1();
        var actual = customerVoiceMapper.toEntity(customerVoiceMapper.toDto(expected));
        assertCustomerVoiceAllPropertiesEquals(expected, actual);
    }
}
