package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ObservationHazardousAsserts.*;
import static com.ocmms.cmms.domain.ObservationHazardousTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ObservationHazardousMapperTest {

    private ObservationHazardousMapper observationHazardousMapper;

    @BeforeEach
    void setUp() {
        observationHazardousMapper = new ObservationHazardousMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getObservationHazardousSample1();
        var actual = observationHazardousMapper.toEntity(observationHazardousMapper.toDto(expected));
        assertObservationHazardousAllPropertiesEquals(expected, actual);
    }
}
