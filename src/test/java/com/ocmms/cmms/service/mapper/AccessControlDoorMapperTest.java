package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.AccessControlDoorAsserts.*;
import static com.ocmms.cmms.domain.AccessControlDoorTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AccessControlDoorMapperTest {

    private AccessControlDoorMapper accessControlDoorMapper;

    @BeforeEach
    void setUp() {
        accessControlDoorMapper = new AccessControlDoorMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAccessControlDoorSample1();
        var actual = accessControlDoorMapper.toEntity(accessControlDoorMapper.toDto(expected));
        assertAccessControlDoorAllPropertiesEquals(expected, actual);
    }
}
