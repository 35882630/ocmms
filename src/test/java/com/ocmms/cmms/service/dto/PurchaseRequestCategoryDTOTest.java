package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PurchaseRequestCategoryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PurchaseRequestCategoryDTO.class);
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO1 = new PurchaseRequestCategoryDTO();
        purchaseRequestCategoryDTO1.setId(1L);
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO2 = new PurchaseRequestCategoryDTO();
        assertThat(purchaseRequestCategoryDTO1).isNotEqualTo(purchaseRequestCategoryDTO2);
        purchaseRequestCategoryDTO2.setId(purchaseRequestCategoryDTO1.getId());
        assertThat(purchaseRequestCategoryDTO1).isEqualTo(purchaseRequestCategoryDTO2);
        purchaseRequestCategoryDTO2.setId(2L);
        assertThat(purchaseRequestCategoryDTO1).isNotEqualTo(purchaseRequestCategoryDTO2);
        purchaseRequestCategoryDTO1.setId(null);
        assertThat(purchaseRequestCategoryDTO1).isNotEqualTo(purchaseRequestCategoryDTO2);
    }
}
