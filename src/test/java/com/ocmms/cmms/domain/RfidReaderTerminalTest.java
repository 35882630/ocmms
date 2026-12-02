package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;
import static com.ocmms.cmms.domain.RfidReaderTerminalTestSamples.*;
import static com.ocmms.cmms.domain.WarehouseTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RfidReaderTerminalTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RfidReaderTerminal.class);
        RfidReaderTerminal rfidReaderTerminal1 = getRfidReaderTerminalSample1();
        RfidReaderTerminal rfidReaderTerminal2 = new RfidReaderTerminal();
        assertThat(rfidReaderTerminal1).isNotEqualTo(rfidReaderTerminal2);

        rfidReaderTerminal2.setId(rfidReaderTerminal1.getId());
        assertThat(rfidReaderTerminal1).isEqualTo(rfidReaderTerminal2);

        rfidReaderTerminal2 = getRfidReaderTerminalSample2();
        assertThat(rfidReaderTerminal1).isNotEqualTo(rfidReaderTerminal2);
    }

    @Test
    void warehouseTest() {
        RfidReaderTerminal rfidReaderTerminal = getRfidReaderTerminalRandomSampleGenerator();
        Warehouse warehouseBack = getWarehouseRandomSampleGenerator();

        rfidReaderTerminal.setWarehouse(warehouseBack);
        assertThat(rfidReaderTerminal.getWarehouse()).isEqualTo(warehouseBack);

        rfidReaderTerminal.warehouse(null);
        assertThat(rfidReaderTerminal.getWarehouse()).isNull();
    }

    @Test
    void functionalLocationTest() {
        RfidReaderTerminal rfidReaderTerminal = getRfidReaderTerminalRandomSampleGenerator();
        FunctionalLocation functionalLocationBack = getFunctionalLocationRandomSampleGenerator();

        rfidReaderTerminal.setFunctionalLocation(functionalLocationBack);
        assertThat(rfidReaderTerminal.getFunctionalLocation()).isEqualTo(functionalLocationBack);

        rfidReaderTerminal.functionalLocation(null);
        assertThat(rfidReaderTerminal.getFunctionalLocation()).isNull();
    }
}
