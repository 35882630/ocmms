package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.QualityIssueAsserts.*;
import static com.ocmms.cmms.domain.QualityIssueTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class QualityIssueMapperTest {

    private QualityIssueMapper qualityIssueMapper;

    @BeforeEach
    void setUp() {
        qualityIssueMapper = new QualityIssueMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getQualityIssueSample1();
        var actual = qualityIssueMapper.toEntity(qualityIssueMapper.toDto(expected));
        assertQualityIssueAllPropertiesEquals(expected, actual);
    }
}
