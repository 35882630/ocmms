package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.TranslationConfiguration;
import com.ocmms.cmms.repository.TranslationConfigurationRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class TranslationConfigurationResource {

    private final TranslationConfigurationRepository repository;

    public TranslationConfigurationResource(TranslationConfigurationRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/i18n/config")
    public List<TranslationConfiguration> getConfiguration() {
        return repository.findAll();
    }

    @PutMapping("/api/admin/i18n/config")
    public TranslationConfiguration save(@Valid @RequestBody TranslationConfiguration configuration) {
        for (String segment : configuration.getKey().split("\\.")) {
            if (segment.equals("__proto__") || segment.equals("constructor") || segment.equals("prototype")) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid translation key");
            }
        }
        return repository.save(configuration);
    }

    @DeleteMapping("/api/admin/i18n/config")
    public ResponseEntity<Void> delete(@RequestParam String key) {
        if (!repository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Translation configuration not found");
        }
        repository.deleteById(key);
        return ResponseEntity.noContent().build();
    }
}
