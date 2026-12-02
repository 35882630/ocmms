package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.RewardRecognitionAsserts.*;
import static com.ocmms.cmms.domain.RewardRecognitionTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RewardRecognitionMapperTest {

    private RewardRecognitionMapper rewardRecognitionMapper;

    @BeforeEach
    void setUp() {
        rewardRecognitionMapper = new RewardRecognitionMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRewardRecognitionSample1();
        var actual = rewardRecognitionMapper.toEntity(rewardRecognitionMapper.toDto(expected));
        assertRewardRecognitionAllPropertiesEquals(expected, actual);
    }
}
