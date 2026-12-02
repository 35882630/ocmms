package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.PurchaseRequestCategoryTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PurchaseRequestCategoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PurchaseRequestCategory.class);
        PurchaseRequestCategory purchaseRequestCategory1 = getPurchaseRequestCategorySample1();
        PurchaseRequestCategory purchaseRequestCategory2 = new PurchaseRequestCategory();
        assertThat(purchaseRequestCategory1).isNotEqualTo(purchaseRequestCategory2);

        purchaseRequestCategory2.setId(purchaseRequestCategory1.getId());
        assertThat(purchaseRequestCategory1).isEqualTo(purchaseRequestCategory2);

        purchaseRequestCategory2 = getPurchaseRequestCategorySample2();
        assertThat(purchaseRequestCategory1).isNotEqualTo(purchaseRequestCategory2);
    }
}
