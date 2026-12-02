package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductLabelTemplateDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductLabelTemplateDTO.class);
        ProductLabelTemplateDTO productLabelTemplateDTO1 = new ProductLabelTemplateDTO();
        productLabelTemplateDTO1.setId(1L);
        ProductLabelTemplateDTO productLabelTemplateDTO2 = new ProductLabelTemplateDTO();
        assertThat(productLabelTemplateDTO1).isNotEqualTo(productLabelTemplateDTO2);
        productLabelTemplateDTO2.setId(productLabelTemplateDTO1.getId());
        assertThat(productLabelTemplateDTO1).isEqualTo(productLabelTemplateDTO2);
        productLabelTemplateDTO2.setId(2L);
        assertThat(productLabelTemplateDTO1).isNotEqualTo(productLabelTemplateDTO2);
        productLabelTemplateDTO1.setId(null);
        assertThat(productLabelTemplateDTO1).isNotEqualTo(productLabelTemplateDTO2);
    }
}
