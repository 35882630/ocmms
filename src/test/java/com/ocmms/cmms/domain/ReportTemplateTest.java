package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MailTemplateTestSamples.*;
import static com.ocmms.cmms.domain.ReportDefineTestSamples.*;
import static com.ocmms.cmms.domain.ReportTemplateTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ReportTemplateTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ReportTemplate.class);
        ReportTemplate reportTemplate1 = getReportTemplateSample1();
        ReportTemplate reportTemplate2 = new ReportTemplate();
        assertThat(reportTemplate1).isNotEqualTo(reportTemplate2);

        reportTemplate2.setId(reportTemplate1.getId());
        assertThat(reportTemplate1).isEqualTo(reportTemplate2);

        reportTemplate2 = getReportTemplateSample2();
        assertThat(reportTemplate1).isNotEqualTo(reportTemplate2);
    }

    @Test
    void mailTemplateTest() {
        ReportTemplate reportTemplate = getReportTemplateRandomSampleGenerator();
        MailTemplate mailTemplateBack = getMailTemplateRandomSampleGenerator();

        reportTemplate.addMailTemplate(mailTemplateBack);
        assertThat(reportTemplate.getMailTemplates()).containsOnly(mailTemplateBack);

        reportTemplate.removeMailTemplate(mailTemplateBack);
        assertThat(reportTemplate.getMailTemplates()).doesNotContain(mailTemplateBack);

        reportTemplate.mailTemplates(new HashSet<>(Set.of(mailTemplateBack)));
        assertThat(reportTemplate.getMailTemplates()).containsOnly(mailTemplateBack);

        reportTemplate.setMailTemplates(new HashSet<>());
        assertThat(reportTemplate.getMailTemplates()).doesNotContain(mailTemplateBack);
    }

    @Test
    void reportDefineTest() {
        ReportTemplate reportTemplate = getReportTemplateRandomSampleGenerator();
        ReportDefine reportDefineBack = getReportDefineRandomSampleGenerator();

        reportTemplate.addReportDefine(reportDefineBack);
        assertThat(reportTemplate.getReportDefines()).containsOnly(reportDefineBack);

        reportTemplate.removeReportDefine(reportDefineBack);
        assertThat(reportTemplate.getReportDefines()).doesNotContain(reportDefineBack);

        reportTemplate.reportDefines(new HashSet<>(Set.of(reportDefineBack)));
        assertThat(reportTemplate.getReportDefines()).containsOnly(reportDefineBack);

        reportTemplate.setReportDefines(new HashSet<>());
        assertThat(reportTemplate.getReportDefines()).doesNotContain(reportDefineBack);
    }
}
