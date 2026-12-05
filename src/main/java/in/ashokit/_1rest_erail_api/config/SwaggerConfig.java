package in.ashokit._1rest_erail_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springdoc.core.models.GroupedOpenApi;

@Configuration
public class SwaggerConfig {

    @Bean
    public GroupedOpenApi apiDoc() {
        return GroupedOpenApi.builder()
                .group("E-Rail API")
                .packagesToScan("in.ashokit._1rest_erail_api.controller")
                .build();
    }
}