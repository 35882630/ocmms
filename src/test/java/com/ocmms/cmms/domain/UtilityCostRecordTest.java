package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.CurrencyTestSamples.*;
import static com.ocmms.cmms.domain.UtilityCostRecordTestSamples.*;
import static com.ocmms.cmms.domain.UtilityMeterTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UtilityCostRecordTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(UtilityCostRecord.class);
        UtilityCostRecord utilityCostRecord1 = getUtilityCostRecordSample1();
        UtilityCostRecord utilityCostRecord2 = new UtilityCostRecord();
        assertThat(utilityCostRecord1).isNotEqualTo(utilityCostRecord2);

        utilityCostRecord2.setId(utilityCostRecord1.getId());
        assertThat(utilityCostRecord1).isEqualTo(utilityCostRecord2);

        utilityCostRecord2 = getUtilityCostRecordSample2();
        assertThat(utilityCostRecord1).isNotEqualTo(utilityCostRecord2);
    }

    @Test
    void meterTest() {
        UtilityCostRecord utilityCostRecord = getUtilityCostRecordRandomSampleGenerator();
        UtilityMeter utilityMeterBack = getUtilityMeterRandomSampleGenerator();

        utilityCostRecord.setMeter(utilityMeterBack);
        assertThat(utilityCostRecord.getMeter()).isEqualTo(utilityMeterBack);

        utilityCostRecord.meter(null);
        assertThat(utilityCostRecord.getMeter()).isNull();
    }

    @Test
    void currencyTest() {
        UtilityCostRecord utilityCostRecord = getUtilityCostRecordRandomSampleGenerator();
        Currency currencyBack = getCurrencyRandomSampleGenerator();

        utilityCostRecord.setCurrency(currencyBack);
        assertThat(utilityCostRecord.getCurrency()).isEqualTo(currencyBack);

        utilityCostRecord.currency(null);
        assertThat(utilityCostRecord.getCurrency()).isNull();
    }
}
