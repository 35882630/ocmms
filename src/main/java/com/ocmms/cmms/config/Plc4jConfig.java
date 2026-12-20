package com.ocmms.cmms.config;

import org.apache.plc4x.java.api.PlcDriverManager;
import org.apache.plc4x.java.utils.cache.CachedPlcConnectionManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Plc4jConfig {

    @Bean(destroyMethod = "close")
    public CachedPlcConnectionManager cachedPlcConnectionManager() {
        return (
            CachedPlcConnectionManager.getBuilder()
                //.withConnectionFactory(PlcDriverManager.getDefault().getConnectionFactory())
                .build()
        );
    }
}
