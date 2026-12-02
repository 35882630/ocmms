package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.ProductItemTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductItemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductItem.class);
        ProductItem productItem1 = getProductItemSample1();
        ProductItem productItem2 = new ProductItem();
        assertThat(productItem1).isNotEqualTo(productItem2);

        productItem2.setId(productItem1.getId());
        assertThat(productItem1).isEqualTo(productItem2);

        productItem2 = getProductItemSample2();
        assertThat(productItem1).isNotEqualTo(productItem2);
    }

    @Test
    void uomTest() {
        ProductItem productItem = getProductItemRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        productItem.setUom(unitOfMeasureBack);
        assertThat(productItem.getUom()).isEqualTo(unitOfMeasureBack);

        productItem.uom(null);
        assertThat(productItem.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        ProductItem productItem = getProductItemRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        productItem.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(productItem.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        productItem.dashboardSubTopic(null);
        assertThat(productItem.getDashboardSubTopic()).isNull();
    }
}
