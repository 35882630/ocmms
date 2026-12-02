package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.ProductGradeTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductGradeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductGrade.class);
        ProductGrade productGrade1 = getProductGradeSample1();
        ProductGrade productGrade2 = new ProductGrade();
        assertThat(productGrade1).isNotEqualTo(productGrade2);

        productGrade2.setId(productGrade1.getId());
        assertThat(productGrade1).isEqualTo(productGrade2);

        productGrade2 = getProductGradeSample2();
        assertThat(productGrade1).isNotEqualTo(productGrade2);
    }

    @Test
    void uomTest() {
        ProductGrade productGrade = getProductGradeRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        productGrade.setUom(unitOfMeasureBack);
        assertThat(productGrade.getUom()).isEqualTo(unitOfMeasureBack);

        productGrade.uom(null);
        assertThat(productGrade.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        ProductGrade productGrade = getProductGradeRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        productGrade.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(productGrade.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        productGrade.dashboardSubTopic(null);
        assertThat(productGrade.getDashboardSubTopic()).isNull();
    }
}
