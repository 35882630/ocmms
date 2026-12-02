package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.LotoHazardousPointTestSamples.*;
import static com.ocmms.cmms.domain.LotoLabelInformationTestSamples.*;
import static com.ocmms.cmms.domain.LotoPotentialHazardousTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class LotoHazardousPointTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LotoHazardousPoint.class);
        LotoHazardousPoint lotoHazardousPoint1 = getLotoHazardousPointSample1();
        LotoHazardousPoint lotoHazardousPoint2 = new LotoHazardousPoint();
        assertThat(lotoHazardousPoint1).isNotEqualTo(lotoHazardousPoint2);

        lotoHazardousPoint2.setId(lotoHazardousPoint1.getId());
        assertThat(lotoHazardousPoint1).isEqualTo(lotoHazardousPoint2);

        lotoHazardousPoint2 = getLotoHazardousPointSample2();
        assertThat(lotoHazardousPoint1).isNotEqualTo(lotoHazardousPoint2);
    }

    @Test
    void lotoPotentialHazardousTest() {
        LotoHazardousPoint lotoHazardousPoint = getLotoHazardousPointRandomSampleGenerator();
        LotoPotentialHazardous lotoPotentialHazardousBack = getLotoPotentialHazardousRandomSampleGenerator();

        lotoHazardousPoint.setLotoPotentialHazardous(lotoPotentialHazardousBack);
        assertThat(lotoHazardousPoint.getLotoPotentialHazardous()).isEqualTo(lotoPotentialHazardousBack);

        lotoHazardousPoint.lotoPotentialHazardous(null);
        assertThat(lotoHazardousPoint.getLotoPotentialHazardous()).isNull();
    }

    @Test
    void developedByTest() {
        LotoHazardousPoint lotoHazardousPoint = getLotoHazardousPointRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        lotoHazardousPoint.setDevelopedBy(organizationMemberBack);
        assertThat(lotoHazardousPoint.getDevelopedBy()).isEqualTo(organizationMemberBack);

        lotoHazardousPoint.developedBy(null);
        assertThat(lotoHazardousPoint.getDevelopedBy()).isNull();
    }

    @Test
    void reviewedByTest() {
        LotoHazardousPoint lotoHazardousPoint = getLotoHazardousPointRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        lotoHazardousPoint.setReviewedBy(organizationMemberBack);
        assertThat(lotoHazardousPoint.getReviewedBy()).isEqualTo(organizationMemberBack);

        lotoHazardousPoint.reviewedBy(null);
        assertThat(lotoHazardousPoint.getReviewedBy()).isNull();
    }

    @Test
    void releasedByTest() {
        LotoHazardousPoint lotoHazardousPoint = getLotoHazardousPointRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        lotoHazardousPoint.setReleasedBy(organizationMemberBack);
        assertThat(lotoHazardousPoint.getReleasedBy()).isEqualTo(organizationMemberBack);

        lotoHazardousPoint.releasedBy(null);
        assertThat(lotoHazardousPoint.getReleasedBy()).isNull();
    }

    @Test
    void lotoLabelInformationTest() {
        LotoHazardousPoint lotoHazardousPoint = getLotoHazardousPointRandomSampleGenerator();
        LotoLabelInformation lotoLabelInformationBack = getLotoLabelInformationRandomSampleGenerator();

        lotoHazardousPoint.addLotoLabelInformation(lotoLabelInformationBack);
        assertThat(lotoHazardousPoint.getLotoLabelInformations()).containsOnly(lotoLabelInformationBack);

        lotoHazardousPoint.removeLotoLabelInformation(lotoLabelInformationBack);
        assertThat(lotoHazardousPoint.getLotoLabelInformations()).doesNotContain(lotoLabelInformationBack);

        lotoHazardousPoint.lotoLabelInformations(new HashSet<>(Set.of(lotoLabelInformationBack)));
        assertThat(lotoHazardousPoint.getLotoLabelInformations()).containsOnly(lotoLabelInformationBack);

        lotoHazardousPoint.setLotoLabelInformations(new HashSet<>());
        assertThat(lotoHazardousPoint.getLotoLabelInformations()).doesNotContain(lotoLabelInformationBack);
    }
}
