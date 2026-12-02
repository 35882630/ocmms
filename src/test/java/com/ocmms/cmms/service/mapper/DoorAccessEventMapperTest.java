package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.DoorAccessEventAsserts.*;
import static com.ocmms.cmms.domain.DoorAccessEventTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DoorAccessEventMapperTest {

    private DoorAccessEventMapper doorAccessEventMapper;

    @BeforeEach
    void setUp() {
        doorAccessEventMapper = new DoorAccessEventMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDoorAccessEventSample1();
        var actual = doorAccessEventMapper.toEntity(doorAccessEventMapper.toDto(expected));
        assertDoorAccessEventAllPropertiesEquals(expected, actual);
    }
}
