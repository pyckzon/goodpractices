package com.casl.examples.configuration;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Map;

public final class ConfigServerRuntime {
    private ConfigServerRuntime() {
    }

    public static ConfigurableApplicationContext startServer() {
        SpringApplication application = new SpringApplication(LocalConfigServerApplication.class);
        application.setBannerMode(Banner.Mode.OFF);
        application.setDefaultProperties(Map.of(
                "spring.application.name", "local-config-server",
                "spring.profiles.active", "native",
                "spring.cloud.config.enabled", "false",
                "spring.cloud.config.server.native.search-locations", "classpath:/config-repo/",
                "spring.cloud.config.server.accept-empty", "false",
                "server.address", "127.0.0.1",
                "server.port", "0",
                "logging.level.root", "ERROR"
        ));
        return application.run();
    }

    public static ConfigurableApplicationContext startClient(int serverPort) {
        SpringApplication application = new SpringApplication(LocalConfigClientApplication.class);
        application.setWebApplicationType(WebApplicationType.NONE);
        application.setBannerMode(Banner.Mode.OFF);
        application.setDefaultProperties(Map.of(
                "spring.application.name", "catalog-client",
                "spring.profiles.active", "demo",
                "spring.cloud.config.enabled", "true",
                "spring.cloud.config.name", "catalog-client",
                "spring.cloud.config.profile", "demo",
                "spring.config.import", "configserver:http://127.0.0.1:" + serverPort, // Si se omite esta propiedad, el cliente no solicita la configuración remota.
                "spring.cloud.config.fail-fast", "true",
                "spring.cloud.config.request-connect-timeout", "2000",
                "spring.cloud.config.request-read-timeout", "3000",
                "logging.level.root", "ERROR"
        ));
        return application.run();
    }
}