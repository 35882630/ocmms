package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RewardRecognitionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RewardRecognitionDTO.class);
        RewardRecognitionDTO rewardRecognitionDTO1 = new RewardRecognitionDTO();
        rewardRecognitionDTO1.setId(1L);
        RewardRecognitionDTO rewardRecognitionDTO2 = new RewardRecognitionDTO();
        assertThat(rewardRecognitionDTO1).isNotEqualTo(rewardRecognitionDTO2);
        rewardRecognitionDTO2.setId(rewardRecognitionDTO1.getId());
        assertThat(rewardRecognitionDTO1).isEqualTo(rewardRecognitionDTO2);
        rewardRecognitionDTO2.setId(2L);
        assertThat(rewardRecognitionDTO1).isNotEqualTo(rewardRecognitionDTO2);
        rewardRecognitionDTO1.setId(null);
        assertThat(rewardRecognitionDTO1).isNotEqualTo(rewardRecognitionDTO2);
    }
}
