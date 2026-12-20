package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialStockDocumentTestSamples.*;
import static com.ocmms.cmms.domain.MaterialStockDocumentTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialStockDocumentTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialStockDocument.class);
        MaterialStockDocument materialStockDocument1 = getMaterialStockDocumentSample1();
        MaterialStockDocument materialStockDocument2 = new MaterialStockDocument();
        assertThat(materialStockDocument1).isNotEqualTo(materialStockDocument2);

        materialStockDocument2.setId(materialStockDocument1.getId());
        assertThat(materialStockDocument1).isEqualTo(materialStockDocument2);

        materialStockDocument2 = getMaterialStockDocumentSample2();
        assertThat(materialStockDocument1).isNotEqualTo(materialStockDocument2);
    }

    @Test
    void originalDocumentTest() {
        MaterialStockDocument materialStockDocument = getMaterialStockDocumentRandomSampleGenerator();
        MaterialStockDocument materialStockDocumentBack = getMaterialStockDocumentRandomSampleGenerator();

        materialStockDocument.setOriginalDocument(materialStockDocumentBack);
        assertThat(materialStockDocument.getOriginalDocument()).isEqualTo(materialStockDocumentBack);

        materialStockDocument.originalDocument(null);
        assertThat(materialStockDocument.getOriginalDocument()).isNull();
    }

    @Test
    void materialStockDocumentTest() {
        MaterialStockDocument materialStockDocument = getMaterialStockDocumentRandomSampleGenerator();
        MaterialStockDocument materialStockDocumentBack = getMaterialStockDocumentRandomSampleGenerator();

        materialStockDocument.setMaterialStockDocument(materialStockDocumentBack);
        assertThat(materialStockDocument.getMaterialStockDocument()).isEqualTo(materialStockDocumentBack);
        assertThat(materialStockDocumentBack.getOriginalDocument()).isEqualTo(materialStockDocument);

        materialStockDocument.materialStockDocument(null);
        assertThat(materialStockDocument.getMaterialStockDocument()).isNull();
        assertThat(materialStockDocumentBack.getOriginalDocument()).isNull();
    }
}
