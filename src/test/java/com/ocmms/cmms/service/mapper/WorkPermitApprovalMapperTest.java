package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WorkPermitApprovalAsserts.*;
import static com.ocmms.cmms.domain.WorkPermitApprovalTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkPermitApprovalMapperTest {

    private WorkPermitApprovalMapper workPermitApprovalMapper;

    @BeforeEach
    void setUp() {
        workPermitApprovalMapper = new WorkPermitApprovalMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkPermitApprovalSample1();
        var actual = workPermitApprovalMapper.toEntity(workPermitApprovalMapper.toDto(expected));
        assertWorkPermitApprovalAllPropertiesEquals(expected, actual);
    }
}
