package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class StockLocationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(StockLocationDTO.class);
        StockLocationDTO stockLocationDTO1 = new StockLocationDTO();
        stockLocationDTO1.setId(1L);
        StockLocationDTO stockLocationDTO2 = new StockLocationDTO();
        assertThat(stockLocationDTO1).isNotEqualTo(stockLocationDTO2);
        stockLocationDTO2.setId(stockLocationDTO1.getId());
        assertThat(stockLocationDTO1).isEqualTo(stockLocationDTO2);
        stockLocationDTO2.setId(2L);
        assertThat(stockLocationDTO1).isNotEqualTo(stockLocationDTO2);
        stockLocationDTO1.setId(null);
        assertThat(stockLocationDTO1).isNotEqualTo(stockLocationDTO2);
    }
}
