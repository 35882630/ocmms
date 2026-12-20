package com.ocmms.cmms.config;

import com.ocmms.cmms.service.EntityDisplayScanner;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class EntityDisplayInitialization implements ApplicationRunner {

    private final EntityDisplayScanner scanner;
    private final ApplicationProperties properties;

    public EntityDisplayInitialization(EntityDisplayScanner scanner, ApplicationProperties properties) {
        this.scanner = scanner;
        this.properties = properties;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (Boolean.TRUE.equals(properties.getLiquibase().getAsyncStart())) {
            throw new IllegalStateException("Entity display scanning requires synchronous Liquibase startup");
        }
        scanner.synchronize();
    }
}
