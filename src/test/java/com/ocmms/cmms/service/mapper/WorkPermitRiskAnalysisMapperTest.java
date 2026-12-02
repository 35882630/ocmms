package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WorkPermitRiskAnalysisAsserts.*;
import static com.ocmms.cmms.domain.WorkPermitRiskAnalysisTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkPermitRiskAnalysisMapperTest {

    private WorkPermitRiskAnalysisMapper workPermitRiskAnalysisMapper;

    @BeforeEach
    void setUp() {
        workPermitRiskAnalysisMapper = new WorkPermitRiskAnalysisMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkPermitRiskAnalysisSample1();
        var actual = workPermitRiskAnalysisMapper.toEntity(workPermitRiskAnalysisMapper.toDto(expected));
        assertWorkPermitRiskAnalysisAllPropertiesEquals(expected, actual);
    }
}
