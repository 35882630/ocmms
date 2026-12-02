package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.OrganizationMemberAsserts.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrganizationMemberMapperTest {

    private OrganizationMemberMapper organizationMemberMapper;

    @BeforeEach
    void setUp() {
        organizationMemberMapper = new OrganizationMemberMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOrganizationMemberSample1();
        var actual = organizationMemberMapper.toEntity(organizationMemberMapper.toDto(expected));
        assertOrganizationMemberAllPropertiesEquals(expected, actual);
    }
}
