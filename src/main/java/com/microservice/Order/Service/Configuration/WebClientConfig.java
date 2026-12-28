package com.microservice.Order.Service.Configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${inventory.service.url}")
    private String url;

    @Bean
    public WebClient orderWebClient() {
        return WebClient.builder()
                .baseUrl(url)
                .build();
    }
}