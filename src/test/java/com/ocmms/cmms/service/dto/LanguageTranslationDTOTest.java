package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LanguageTranslationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LanguageTranslationDTO.class);
        LanguageTranslationDTO languageTranslationDTO1 = new LanguageTranslationDTO();
        languageTranslationDTO1.setId(1L);
        LanguageTranslationDTO languageTranslationDTO2 = new LanguageTranslationDTO();
        assertThat(languageTranslationDTO1).isNotEqualTo(languageTranslationDTO2);
        languageTranslationDTO2.setId(languageTranslationDTO1.getId());
        assertThat(languageTranslationDTO1).isEqualTo(languageTranslationDTO2);
        languageTranslationDTO2.setId(2L);
        assertThat(languageTranslationDTO1).isNotEqualTo(languageTranslationDTO2);
        languageTranslationDTO1.setId(null);
        assertThat(languageTranslationDTO1).isNotEqualTo(languageTranslationDTO2);
    }
}
