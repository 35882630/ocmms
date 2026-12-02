package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MailTemplateTestSamples.*;
import static com.ocmms.cmms.domain.ReportTemplateTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class MailTemplateTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MailTemplate.class);
        MailTemplate mailTemplate1 = getMailTemplateSample1();
        MailTemplate mailTemplate2 = new MailTemplate();
        assertThat(mailTemplate1).isNotEqualTo(mailTemplate2);

        mailTemplate2.setId(mailTemplate1.getId());
        assertThat(mailTemplate1).isEqualTo(mailTemplate2);

        mailTemplate2 = getMailTemplateSample2();
        assertThat(mailTemplate1).isNotEqualTo(mailTemplate2);
    }

    @Test
    void reportTemplateTest() {
        MailTemplate mailTemplate = getMailTemplateRandomSampleGenerator();
        ReportTemplate reportTemplateBack = getReportTemplateRandomSampleGenerator();

        mailTemplate.addReportTemplate(reportTemplateBack);
        assertThat(mailTemplate.getReportTemplates()).containsOnly(reportTemplateBack);
        assertThat(reportTemplateBack.getMailTemplates()).containsOnly(mailTemplate);

        mailTemplate.removeReportTemplate(reportTemplateBack);
        assertThat(mailTemplate.getReportTemplates()).doesNotContain(reportTemplateBack);
        assertThat(reportTemplateBack.getMailTemplates()).doesNotContain(mailTemplate);

        mailTemplate.reportTemplates(new HashSet<>(Set.of(reportTemplateBack)));
        assertThat(mailTemplate.getReportTemplates()).containsOnly(reportTemplateBack);
        assertThat(reportTemplateBack.getMailTemplates()).containsOnly(mailTemplate);

        mailTemplate.setReportTemplates(new HashSet<>());
        assertThat(mailTemplate.getReportTemplates()).doesNotContain(reportTemplateBack);
        assertThat(reportTemplateBack.getMailTemplates()).doesNotContain(mailTemplate);
    }
}
