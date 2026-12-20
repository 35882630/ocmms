package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialInventoryTestSamples.*;
import static com.ocmms.cmms.domain.MaterialStockDocumentTestSamples.*;
import static com.ocmms.cmms.domain.MaterialStockLineTestSamples.*;
import static com.ocmms.cmms.domain.ProcurementInformationTestSamples.*;
import static com.ocmms.cmms.domain.StockLocationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialStockLineTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialStockLine.class);
        MaterialStockLine materialStockLine1 = getMaterialStockLineSample1();
        MaterialStockLine materialStockLine2 = new MaterialStockLine();
        assertThat(materialStockLine1).isNotEqualTo(materialStockLine2);

        materialStockLine2.setId(materialStockLine1.getId());
        assertThat(materialStockLine1).isEqualTo(materialStockLine2);

        materialStockLine2 = getMaterialStockLineSample2();
        assertThat(materialStockLine1).isNotEqualTo(materialStockLine2);
    }

    @Test
    void documentTest() {
        MaterialStockLine materialStockLine = getMaterialStockLineRandomSampleGenerator();
        MaterialStockDocument materialStockDocumentBack = getMaterialStockDocumentRandomSampleGenerator();

        materialStockLine.setDocument(materialStockDocumentBack);
        assertThat(materialStockLine.getDocument()).isEqualTo(materialStockDocumentBack);

        materialStockLine.document(null);
        assertThat(materialStockLine.getDocument()).isNull();
    }

    @Test
    void materialTest() {
        MaterialStockLine materialStockLine = getMaterialStockLineRandomSampleGenerator();
        MaterialInventory materialInventoryBack = getMaterialInventoryRandomSampleGenerator();

        materialStockLine.setMaterial(materialInventoryBack);
        assertThat(materialStockLine.getMaterial()).isEqualTo(materialInventoryBack);

        materialStockLine.material(null);
        assertThat(materialStockLine.getMaterial()).isNull();
    }

    @Test
    void locationTest() {
        MaterialStockLine materialStockLine = getMaterialStockLineRandomSampleGenerator();
        StockLocation stockLocationBack = getStockLocationRandomSampleGenerator();

        materialStockLine.setLocation(stockLocationBack);
        assertThat(materialStockLine.getLocation()).isEqualTo(stockLocationBack);

        materialStockLine.location(null);
        assertThat(materialStockLine.getLocation()).isNull();
    }

    @Test
    void procurementTest() {
        MaterialStockLine materialStockLine = getMaterialStockLineRandomSampleGenerator();
        ProcurementInformation procurementInformationBack = getProcurementInformationRandomSampleGenerator();

        materialStockLine.setProcurement(procurementInformationBack);
        assertThat(materialStockLine.getProcurement()).isEqualTo(procurementInformationBack);

        materialStockLine.procurement(null);
        assertThat(materialStockLine.getProcurement()).isNull();
    }
}
