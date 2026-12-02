package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TotalFinishedGoodsDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TotalFinishedGoodsDTO.class);
        TotalFinishedGoodsDTO totalFinishedGoodsDTO1 = new TotalFinishedGoodsDTO();
        totalFinishedGoodsDTO1.setId(1L);
        TotalFinishedGoodsDTO totalFinishedGoodsDTO2 = new TotalFinishedGoodsDTO();
        assertThat(totalFinishedGoodsDTO1).isNotEqualTo(totalFinishedGoodsDTO2);
        totalFinishedGoodsDTO2.setId(totalFinishedGoodsDTO1.getId());
        assertThat(totalFinishedGoodsDTO1).isEqualTo(totalFinishedGoodsDTO2);
        totalFinishedGoodsDTO2.setId(2L);
        assertThat(totalFinishedGoodsDTO1).isNotEqualTo(totalFinishedGoodsDTO2);
        totalFinishedGoodsDTO1.setId(null);
        assertThat(totalFinishedGoodsDTO1).isNotEqualTo(totalFinishedGoodsDTO2);
    }
}
