package com.microservice.Order.Service.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    @Bean
    public WebClient inventoryWebClient(
            @Value("${inventory.service.url}") String url) {

        return WebClient.builder()
                .baseUrl(url)
                .build();
    }
}
