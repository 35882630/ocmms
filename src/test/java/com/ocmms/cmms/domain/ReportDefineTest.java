package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ReportDefineTestSamples.*;
import static com.ocmms.cmms.domain.ReportTemplateTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ReportDefineTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ReportDefine.class);
        ReportDefine reportDefine1 = getReportDefineSample1();
        ReportDefine reportDefine2 = new ReportDefine();
        assertThat(reportDefine1).isNotEqualTo(reportDefine2);

        reportDefine2.setId(reportDefine1.getId());
        assertThat(reportDefine1).isEqualTo(reportDefine2);

        reportDefine2 = getReportDefineSample2();
        assertThat(reportDefine1).isNotEqualTo(reportDefine2);
    }

    @Test
    void reportTemplateTest() {
        ReportDefine reportDefine = getReportDefineRandomSampleGenerator();
        ReportTemplate reportTemplateBack = getReportTemplateRandomSampleGenerator();

        reportDefine.addReportTemplate(reportTemplateBack);
        assertThat(reportDefine.getReportTemplates()).containsOnly(reportTemplateBack);
        assertThat(reportTemplateBack.getReportDefines()).containsOnly(reportDefine);

        reportDefine.removeReportTemplate(reportTemplateBack);
        assertThat(reportDefine.getReportTemplates()).doesNotContain(reportTemplateBack);
        assertThat(reportTemplateBack.getReportDefines()).doesNotContain(reportDefine);

        reportDefine.reportTemplates(new HashSet<>(Set.of(reportTemplateBack)));
        assertThat(reportDefine.getReportTemplates()).containsOnly(reportTemplateBack);
        assertThat(reportTemplateBack.getReportDefines()).containsOnly(reportDefine);

        reportDefine.setReportTemplates(new HashSet<>());
        assertThat(reportDefine.getReportTemplates()).doesNotContain(reportTemplateBack);
        assertThat(reportTemplateBack.getReportDefines()).doesNotContain(reportDefine);
    }
}
