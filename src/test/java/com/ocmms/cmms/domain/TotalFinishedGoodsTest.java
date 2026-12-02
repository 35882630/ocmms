package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.TotalFinishedGoodsTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TotalFinishedGoodsTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TotalFinishedGoods.class);
        TotalFinishedGoods totalFinishedGoods1 = getTotalFinishedGoodsSample1();
        TotalFinishedGoods totalFinishedGoods2 = new TotalFinishedGoods();
        assertThat(totalFinishedGoods1).isNotEqualTo(totalFinishedGoods2);

        totalFinishedGoods2.setId(totalFinishedGoods1.getId());
        assertThat(totalFinishedGoods1).isEqualTo(totalFinishedGoods2);

        totalFinishedGoods2 = getTotalFinishedGoodsSample2();
        assertThat(totalFinishedGoods1).isNotEqualTo(totalFinishedGoods2);
    }

    @Test
    void uomTest() {
        TotalFinishedGoods totalFinishedGoods = getTotalFinishedGoodsRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        totalFinishedGoods.setUom(unitOfMeasureBack);
        assertThat(totalFinishedGoods.getUom()).isEqualTo(unitOfMeasureBack);

        totalFinishedGoods.uom(null);
        assertThat(totalFinishedGoods.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        TotalFinishedGoods totalFinishedGoods = getTotalFinishedGoodsRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        totalFinishedGoods.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(totalFinishedGoods.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        totalFinishedGoods.dashboardSubTopic(null);
        assertThat(totalFinishedGoods.getDashboardSubTopic()).isNull();
    }
}
