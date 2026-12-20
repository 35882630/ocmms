package com.ocmms.cmms.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.domain.TranslationConfiguration;
import com.ocmms.cmms.repository.TranslationConfigurationRepository;
import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

class TranslationConfigurationResourceTest {

    private final TranslationConfigurationRepository repository = mock(TranslationConfigurationRepository.class);
    private final TranslationConfigurationResource resource = new TranslationConfigurationResource(repository);

    @Test
    void savesValidConfigurationAndRejectsUnsafeKeys() {
        TranslationConfiguration entry = entry("global.title");
        when(repository.save(entry)).thenReturn(entry);
        assertThat(resource.save(entry)).isSameAs(entry);

        assertThatThrownBy(() -> resource.save(entry("__proto__.title"))).isInstanceOf(ResponseStatusException.class);
        verify(repository, times(1)).save(any());
    }

    @Test
    void validatesKeyAndAllowsMissingOrEmptyTranslations() {
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            TranslationConfiguration entry = entry("global.title");
            assertThat(factory.getValidator().validate(entry)).isEmpty();
            entry.setKey("bad key");
            entry.setZh("");
            assertThat(factory.getValidator().validate(entry)).hasSize(1);
            entry.setKey("global.title");
            entry.setEn(null);
            assertThat(factory.getValidator().validate(entry)).isEmpty();
        }
    }

    @Test
    void deletesExistingConfigurationAndReportsMissingKey() {
        when(repository.existsById("global.title")).thenReturn(true);
        assertThat(resource.delete("global.title").getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        verify(repository).deleteById("global.title");
        assertThatThrownBy(() -> resource.delete("missing")).isInstanceOf(ResponseStatusException.class);
    }

    private TranslationConfiguration entry(String key) {
        TranslationConfiguration entry = new TranslationConfiguration();
        entry.setKey(key);
        entry.setZh("Chinese");
        entry.setEn("English");
        return entry;
    }
}
