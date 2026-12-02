package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductGradeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductGradeDTO.class);
        ProductGradeDTO productGradeDTO1 = new ProductGradeDTO();
        productGradeDTO1.setId(1L);
        ProductGradeDTO productGradeDTO2 = new ProductGradeDTO();
        assertThat(productGradeDTO1).isNotEqualTo(productGradeDTO2);
        productGradeDTO2.setId(productGradeDTO1.getId());
        assertThat(productGradeDTO1).isEqualTo(productGradeDTO2);
        productGradeDTO2.setId(2L);
        assertThat(productGradeDTO1).isNotEqualTo(productGradeDTO2);
        productGradeDTO1.setId(null);
        assertThat(productGradeDTO1).isNotEqualTo(productGradeDTO2);
    }
}
