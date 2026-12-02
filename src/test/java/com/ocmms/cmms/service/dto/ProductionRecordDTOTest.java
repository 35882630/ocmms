package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductionRecordDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductionRecordDTO.class);
        ProductionRecordDTO productionRecordDTO1 = new ProductionRecordDTO();
        productionRecordDTO1.setId(1L);
        ProductionRecordDTO productionRecordDTO2 = new ProductionRecordDTO();
        assertThat(productionRecordDTO1).isNotEqualTo(productionRecordDTO2);
        productionRecordDTO2.setId(productionRecordDTO1.getId());
        assertThat(productionRecordDTO1).isEqualTo(productionRecordDTO2);
        productionRecordDTO2.setId(2L);
        assertThat(productionRecordDTO1).isNotEqualTo(productionRecordDTO2);
        productionRecordDTO1.setId(null);
        assertThat(productionRecordDTO1).isNotEqualTo(productionRecordDTO2);
    }
}
