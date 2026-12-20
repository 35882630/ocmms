package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.LanguageTranslationAsserts.*;
import static com.ocmms.cmms.domain.LanguageTranslationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LanguageTranslationMapperTest {

    private LanguageTranslationMapper languageTranslationMapper;

    @BeforeEach
    void setUp() {
        languageTranslationMapper = new LanguageTranslationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getLanguageTranslationSample1();
        var actual = languageTranslationMapper.toEntity(languageTranslationMapper.toDto(expected));
        assertLanguageTranslationAllPropertiesEquals(expected, actual);
    }
}
