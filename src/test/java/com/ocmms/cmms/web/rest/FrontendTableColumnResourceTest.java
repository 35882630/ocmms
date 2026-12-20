package com.ocmms.cmms.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.domain.FrontendTableColumn;
import com.ocmms.cmms.repository.FrontendTableColumnRepository;
import jakarta.validation.Validation;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

class FrontendTableColumnResourceTest {

    @Test
    void requiresAllSettingsAndValidWidths() {
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            assertThat(factory.getValidator().validate(new FrontendTableColumnResource.Update(null, null, null, null))).hasSize(4);
            assertThat(factory.getValidator().validate(new FrontendTableColumnResource.Update(true, true, 2001, -1))).hasSize(2);
        }
    }

    @Test
    void rejectsEnablingSortingForUnsupportedFields() {
        FrontendTableColumnRepository repository = mock(FrontendTableColumnRepository.class);
        when(repository.findById(1L)).thenReturn(Optional.of(new FrontendTableColumn()));
        FrontendTableColumnResource resource = new FrontendTableColumnResource(repository);
        assertThatThrownBy(() -> resource.update(1L, new FrontendTableColumnResource.Update(true, true, 0, 0))).isInstanceOf(
            ResponseStatusException.class
        );
        verify(repository, never()).save(any());
    }
}
