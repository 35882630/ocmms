package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialInventoryTestSamples.*;
import static com.ocmms.cmms.domain.MaterialStockBalanceTestSamples.*;
import static com.ocmms.cmms.domain.StockLocationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialStockBalanceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialStockBalance.class);
        MaterialStockBalance materialStockBalance1 = getMaterialStockBalanceSample1();
        MaterialStockBalance materialStockBalance2 = new MaterialStockBalance();
        assertThat(materialStockBalance1).isNotEqualTo(materialStockBalance2);

        materialStockBalance2.setId(materialStockBalance1.getId());
        assertThat(materialStockBalance1).isEqualTo(materialStockBalance2);

        materialStockBalance2 = getMaterialStockBalanceSample2();
        assertThat(materialStockBalance1).isNotEqualTo(materialStockBalance2);
    }

    @Test
    void materialTest() {
        MaterialStockBalance materialStockBalance = getMaterialStockBalanceRandomSampleGenerator();
        MaterialInventory materialInventoryBack = getMaterialInventoryRandomSampleGenerator();

        materialStockBalance.setMaterial(materialInventoryBack);
        assertThat(materialStockBalance.getMaterial()).isEqualTo(materialInventoryBack);

        materialStockBalance.material(null);
        assertThat(materialStockBalance.getMaterial()).isNull();
    }

    @Test
    void locationTest() {
        MaterialStockBalance materialStockBalance = getMaterialStockBalanceRandomSampleGenerator();
        StockLocation stockLocationBack = getStockLocationRandomSampleGenerator();

        materialStockBalance.setLocation(stockLocationBack);
        assertThat(materialStockBalance.getLocation()).isEqualTo(stockLocationBack);

        materialStockBalance.location(null);
        assertThat(materialStockBalance.getLocation()).isNull();
    }
}
