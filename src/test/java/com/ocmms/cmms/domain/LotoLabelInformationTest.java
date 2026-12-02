package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.LotoGeneralInformationTestSamples.*;
import static com.ocmms.cmms.domain.LotoHazardousPointTestSamples.*;
import static com.ocmms.cmms.domain.LotoLabelInformationTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class LotoLabelInformationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LotoLabelInformation.class);
        LotoLabelInformation lotoLabelInformation1 = getLotoLabelInformationSample1();
        LotoLabelInformation lotoLabelInformation2 = new LotoLabelInformation();
        assertThat(lotoLabelInformation1).isNotEqualTo(lotoLabelInformation2);

        lotoLabelInformation2.setId(lotoLabelInformation1.getId());
        assertThat(lotoLabelInformation1).isEqualTo(lotoLabelInformation2);

        lotoLabelInformation2 = getLotoLabelInformationSample2();
        assertThat(lotoLabelInformation1).isNotEqualTo(lotoLabelInformation2);
    }

    @Test
    void developedByTest() {
        LotoLabelInformation lotoLabelInformation = getLotoLabelInformationRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        lotoLabelInformation.setDevelopedBy(organizationMemberBack);
        assertThat(lotoLabelInformation.getDevelopedBy()).isEqualTo(organizationMemberBack);

        lotoLabelInformation.developedBy(null);
        assertThat(lotoLabelInformation.getDevelopedBy()).isNull();
    }

    @Test
    void reviewedByTest() {
        LotoLabelInformation lotoLabelInformation = getLotoLabelInformationRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        lotoLabelInformation.setReviewedBy(organizationMemberBack);
        assertThat(lotoLabelInformation.getReviewedBy()).isEqualTo(organizationMemberBack);

        lotoLabelInformation.reviewedBy(null);
        assertThat(lotoLabelInformation.getReviewedBy()).isNull();
    }

    @Test
    void releasedByTest() {
        LotoLabelInformation lotoLabelInformation = getLotoLabelInformationRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        lotoLabelInformation.setReleasedBy(organizationMemberBack);
        assertThat(lotoLabelInformation.getReleasedBy()).isEqualTo(organizationMemberBack);

        lotoLabelInformation.releasedBy(null);
        assertThat(lotoLabelInformation.getReleasedBy()).isNull();
    }

    @Test
    void lotoGeneralInformationTest() {
        LotoLabelInformation lotoLabelInformation = getLotoLabelInformationRandomSampleGenerator();
        LotoGeneralInformation lotoGeneralInformationBack = getLotoGeneralInformationRandomSampleGenerator();

        lotoLabelInformation.setLotoGeneralInformation(lotoGeneralInformationBack);
        assertThat(lotoLabelInformation.getLotoGeneralInformation()).isEqualTo(lotoGeneralInformationBack);

        lotoLabelInformation.lotoGeneralInformation(null);
        assertThat(lotoLabelInformation.getLotoGeneralInformation()).isNull();
    }

    @Test
    void lotoHazardousPointTest() {
        LotoLabelInformation lotoLabelInformation = getLotoLabelInformationRandomSampleGenerator();
        LotoHazardousPoint lotoHazardousPointBack = getLotoHazardousPointRandomSampleGenerator();

        lotoLabelInformation.addLotoHazardousPoint(lotoHazardousPointBack);
        assertThat(lotoLabelInformation.getLotoHazardousPoints()).containsOnly(lotoHazardousPointBack);
        assertThat(lotoHazardousPointBack.getLotoLabelInformations()).containsOnly(lotoLabelInformation);

        lotoLabelInformation.removeLotoHazardousPoint(lotoHazardousPointBack);
        assertThat(lotoLabelInformation.getLotoHazardousPoints()).doesNotContain(lotoHazardousPointBack);
        assertThat(lotoHazardousPointBack.getLotoLabelInformations()).doesNotContain(lotoLabelInformation);

        lotoLabelInformation.lotoHazardousPoints(new HashSet<>(Set.of(lotoHazardousPointBack)));
        assertThat(lotoLabelInformation.getLotoHazardousPoints()).containsOnly(lotoHazardousPointBack);
        assertThat(lotoHazardousPointBack.getLotoLabelInformations()).containsOnly(lotoLabelInformation);

        lotoLabelInformation.setLotoHazardousPoints(new HashSet<>());
        assertThat(lotoLabelInformation.getLotoHazardousPoints()).doesNotContain(lotoHazardousPointBack);
        assertThat(lotoHazardousPointBack.getLotoLabelInformations()).doesNotContain(lotoLabelInformation);
    }
}
