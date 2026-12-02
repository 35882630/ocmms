package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ProcessAlarmChangeLogTestSamples.*;
import static com.ocmms.cmms.domain.ProcessAlarmDefinitionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProcessAlarmChangeLogTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProcessAlarmChangeLog.class);
        ProcessAlarmChangeLog processAlarmChangeLog1 = getProcessAlarmChangeLogSample1();
        ProcessAlarmChangeLog processAlarmChangeLog2 = new ProcessAlarmChangeLog();
        assertThat(processAlarmChangeLog1).isNotEqualTo(processAlarmChangeLog2);

        processAlarmChangeLog2.setId(processAlarmChangeLog1.getId());
        assertThat(processAlarmChangeLog1).isEqualTo(processAlarmChangeLog2);

        processAlarmChangeLog2 = getProcessAlarmChangeLogSample2();
        assertThat(processAlarmChangeLog1).isNotEqualTo(processAlarmChangeLog2);
    }

    @Test
    void releasedByTest() {
        ProcessAlarmChangeLog processAlarmChangeLog = getProcessAlarmChangeLogRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        processAlarmChangeLog.setReleasedBy(organizationMemberBack);
        assertThat(processAlarmChangeLog.getReleasedBy()).isEqualTo(organizationMemberBack);

        processAlarmChangeLog.releasedBy(null);
        assertThat(processAlarmChangeLog.getReleasedBy()).isNull();
    }

    @Test
    void reviewedByTest() {
        ProcessAlarmChangeLog processAlarmChangeLog = getProcessAlarmChangeLogRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        processAlarmChangeLog.setReviewedBy(organizationMemberBack);
        assertThat(processAlarmChangeLog.getReviewedBy()).isEqualTo(organizationMemberBack);

        processAlarmChangeLog.reviewedBy(null);
        assertThat(processAlarmChangeLog.getReviewedBy()).isNull();
    }

    @Test
    void developedByTest() {
        ProcessAlarmChangeLog processAlarmChangeLog = getProcessAlarmChangeLogRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        processAlarmChangeLog.setDevelopedBy(organizationMemberBack);
        assertThat(processAlarmChangeLog.getDevelopedBy()).isEqualTo(organizationMemberBack);

        processAlarmChangeLog.developedBy(null);
        assertThat(processAlarmChangeLog.getDevelopedBy()).isNull();
    }

    @Test
    void processAlarmDefinitionTest() {
        ProcessAlarmChangeLog processAlarmChangeLog = getProcessAlarmChangeLogRandomSampleGenerator();
        ProcessAlarmDefinition processAlarmDefinitionBack = getProcessAlarmDefinitionRandomSampleGenerator();

        processAlarmChangeLog.setProcessAlarmDefinition(processAlarmDefinitionBack);
        assertThat(processAlarmChangeLog.getProcessAlarmDefinition()).isEqualTo(processAlarmDefinitionBack);

        processAlarmChangeLog.processAlarmDefinition(null);
        assertThat(processAlarmChangeLog.getProcessAlarmDefinition()).isNull();
    }
}
