package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UnitOfMeasureTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(UnitOfMeasure.class);
        UnitOfMeasure unitOfMeasure1 = getUnitOfMeasureSample1();
        UnitOfMeasure unitOfMeasure2 = new UnitOfMeasure();
        assertThat(unitOfMeasure1).isNotEqualTo(unitOfMeasure2);

        unitOfMeasure2.setId(unitOfMeasure1.getId());
        assertThat(unitOfMeasure1).isEqualTo(unitOfMeasure2);

        unitOfMeasure2 = getUnitOfMeasureSample2();
        assertThat(unitOfMeasure1).isNotEqualTo(unitOfMeasure2);
    }
}
