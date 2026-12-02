package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.AccessMemberAsserts.*;
import static com.ocmms.cmms.domain.AccessMemberTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AccessMemberMapperTest {

    private AccessMemberMapper accessMemberMapper;

    @BeforeEach
    void setUp() {
        accessMemberMapper = new AccessMemberMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAccessMemberSample1();
        var actual = accessMemberMapper.toEntity(accessMemberMapper.toDto(expected));
        assertAccessMemberAllPropertiesEquals(expected, actual);
    }
}
