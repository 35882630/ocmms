package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ObservationStatusAsserts.*;
import static com.ocmms.cmms.domain.ObservationStatusTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ObservationStatusMapperTest {

    private ObservationStatusMapper observationStatusMapper;

    @BeforeEach
    void setUp() {
        observationStatusMapper = new ObservationStatusMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getObservationStatusSample1();
        var actual = observationStatusMapper.toEntity(observationStatusMapper.toDto(expected));
        assertObservationStatusAllPropertiesEquals(expected, actual);
    }
}
