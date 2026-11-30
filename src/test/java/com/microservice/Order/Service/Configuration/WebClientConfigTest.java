package com.microservice.Order.Service.Configuration;


import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WebClientConfigTest {

    private final WebClientConfig webClientConfig =
            new WebClientConfig();


    @Test
    void testInventoryWebClient() {


        String inventoryUrl = "http://localhost:8082";


        WebClient webClient =
                webClientConfig.inventoryWebClient(inventoryUrl);

        assertNotNull(webClient);
    }

}