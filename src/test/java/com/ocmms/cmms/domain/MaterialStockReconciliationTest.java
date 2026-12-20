package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialStockReconciliationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialStockReconciliationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialStockReconciliation.class);
        MaterialStockReconciliation materialStockReconciliation1 = getMaterialStockReconciliationSample1();
        MaterialStockReconciliation materialStockReconciliation2 = new MaterialStockReconciliation();
        assertThat(materialStockReconciliation1).isNotEqualTo(materialStockReconciliation2);

        materialStockReconciliation2.setId(materialStockReconciliation1.getId());
        assertThat(materialStockReconciliation1).isEqualTo(materialStockReconciliation2);

        materialStockReconciliation2 = getMaterialStockReconciliationSample2();
        assertThat(materialStockReconciliation1).isNotEqualTo(materialStockReconciliation2);
    }
}
