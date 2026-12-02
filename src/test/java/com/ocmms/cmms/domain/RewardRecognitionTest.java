package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static com.ocmms.cmms.domain.RewardRecognitionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RewardRecognitionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RewardRecognition.class);
        RewardRecognition rewardRecognition1 = getRewardRecognitionSample1();
        RewardRecognition rewardRecognition2 = new RewardRecognition();
        assertThat(rewardRecognition1).isNotEqualTo(rewardRecognition2);

        rewardRecognition2.setId(rewardRecognition1.getId());
        assertThat(rewardRecognition1).isEqualTo(rewardRecognition2);

        rewardRecognition2 = getRewardRecognitionSample2();
        assertThat(rewardRecognition1).isNotEqualTo(rewardRecognition2);
    }

    @Test
    void memberTest() {
        RewardRecognition rewardRecognition = getRewardRecognitionRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        rewardRecognition.setMember(organizationMemberBack);
        assertThat(rewardRecognition.getMember()).isEqualTo(organizationMemberBack);

        rewardRecognition.member(null);
        assertThat(rewardRecognition.getMember()).isNull();
    }

    @Test
    void releaseTest() {
        RewardRecognition rewardRecognition = getRewardRecognitionRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        rewardRecognition.setRelease(organizationBack);
        assertThat(rewardRecognition.getRelease()).isEqualTo(organizationBack);

        rewardRecognition.release(null);
        assertThat(rewardRecognition.getRelease()).isNull();
    }
}
