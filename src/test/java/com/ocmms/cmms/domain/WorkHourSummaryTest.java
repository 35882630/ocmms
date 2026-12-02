package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;
import static com.ocmms.cmms.domain.WorkHourSummaryTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkHourSummaryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkHourSummary.class);
        WorkHourSummary workHourSummary1 = getWorkHourSummarySample1();
        WorkHourSummary workHourSummary2 = new WorkHourSummary();
        assertThat(workHourSummary1).isNotEqualTo(workHourSummary2);

        workHourSummary2.setId(workHourSummary1.getId());
        assertThat(workHourSummary1).isEqualTo(workHourSummary2);

        workHourSummary2 = getWorkHourSummarySample2();
        assertThat(workHourSummary1).isNotEqualTo(workHourSummary2);
    }

    @Test
    void memberTest() {
        WorkHourSummary workHourSummary = getWorkHourSummaryRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        workHourSummary.setMember(organizationMemberBack);
        assertThat(workHourSummary.getMember()).isEqualTo(organizationMemberBack);

        workHourSummary.member(null);
        assertThat(workHourSummary.getMember()).isNull();
    }

    @Test
    void plantSectionTest() {
        WorkHourSummary workHourSummary = getWorkHourSummaryRandomSampleGenerator();
        PlantSection plantSectionBack = getPlantSectionRandomSampleGenerator();

        workHourSummary.setPlantSection(plantSectionBack);
        assertThat(workHourSummary.getPlantSection()).isEqualTo(plantSectionBack);

        workHourSummary.plantSection(null);
        assertThat(workHourSummary.getPlantSection()).isNull();
    }
}
