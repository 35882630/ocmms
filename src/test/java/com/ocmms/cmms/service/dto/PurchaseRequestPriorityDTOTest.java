package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PurchaseRequestPriorityDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PurchaseRequestPriorityDTO.class);
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO1 = new PurchaseRequestPriorityDTO();
        purchaseRequestPriorityDTO1.setId(1L);
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO2 = new PurchaseRequestPriorityDTO();
        assertThat(purchaseRequestPriorityDTO1).isNotEqualTo(purchaseRequestPriorityDTO2);
        purchaseRequestPriorityDTO2.setId(purchaseRequestPriorityDTO1.getId());
        assertThat(purchaseRequestPriorityDTO1).isEqualTo(purchaseRequestPriorityDTO2);
        purchaseRequestPriorityDTO2.setId(2L);
        assertThat(purchaseRequestPriorityDTO1).isNotEqualTo(purchaseRequestPriorityDTO2);
        purchaseRequestPriorityDTO1.setId(null);
        assertThat(purchaseRequestPriorityDTO1).isNotEqualTo(purchaseRequestPriorityDTO2);
    }
}
