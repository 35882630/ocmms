package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.StockLocationTestSamples.*;
import static com.ocmms.cmms.domain.WarehouseTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class StockLocationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(StockLocation.class);
        StockLocation stockLocation1 = getStockLocationSample1();
        StockLocation stockLocation2 = new StockLocation();
        assertThat(stockLocation1).isNotEqualTo(stockLocation2);

        stockLocation2.setId(stockLocation1.getId());
        assertThat(stockLocation1).isEqualTo(stockLocation2);

        stockLocation2 = getStockLocationSample2();
        assertThat(stockLocation1).isNotEqualTo(stockLocation2);
    }

    @Test
    void warehouseTest() {
        StockLocation stockLocation = getStockLocationRandomSampleGenerator();
        Warehouse warehouseBack = getWarehouseRandomSampleGenerator();

        stockLocation.setWarehouse(warehouseBack);
        assertThat(stockLocation.getWarehouse()).isEqualTo(warehouseBack);

        stockLocation.warehouse(null);
        assertThat(stockLocation.getWarehouse()).isNull();
    }
}
