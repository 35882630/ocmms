package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.PurchaseRequestPriorityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PurchaseRequestPriorityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PurchaseRequestPriority.class);
        PurchaseRequestPriority purchaseRequestPriority1 = getPurchaseRequestPrioritySample1();
        PurchaseRequestPriority purchaseRequestPriority2 = new PurchaseRequestPriority();
        assertThat(purchaseRequestPriority1).isNotEqualTo(purchaseRequestPriority2);

        purchaseRequestPriority2.setId(purchaseRequestPriority1.getId());
        assertThat(purchaseRequestPriority1).isEqualTo(purchaseRequestPriority2);

        purchaseRequestPriority2 = getPurchaseRequestPrioritySample2();
        assertThat(purchaseRequestPriority1).isNotEqualTo(purchaseRequestPriority2);
    }
}
