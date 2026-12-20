package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.LanguageTranslationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LanguageTranslationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LanguageTranslation.class);
        LanguageTranslation languageTranslation1 = getLanguageTranslationSample1();
        LanguageTranslation languageTranslation2 = new LanguageTranslation();
        assertThat(languageTranslation1).isNotEqualTo(languageTranslation2);

        languageTranslation2.setId(languageTranslation1.getId());
        assertThat(languageTranslation1).isEqualTo(languageTranslation2);

        languageTranslation2 = getLanguageTranslationSample2();
        assertThat(languageTranslation1).isNotEqualTo(languageTranslation2);
    }
}
