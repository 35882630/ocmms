package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProcessOrderAsserts.*;
import static com.ocmms.cmms.domain.ProcessOrderTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProcessOrderMapperTest {

    private ProcessOrderMapper processOrderMapper;

    @BeforeEach
    void setUp() {
        processOrderMapper = new ProcessOrderMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProcessOrderSample1();
        var actual = processOrderMapper.toEntity(processOrderMapper.toDto(expected));
        assertProcessOrderAllPropertiesEquals(expected, actual);
    }
}
