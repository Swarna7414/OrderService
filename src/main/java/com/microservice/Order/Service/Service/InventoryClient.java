package com.microservice.Order.Service.Service;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class InventoryClient {
    private final WebClient webClient;

    public InventoryClient(WebClient inventoryWebClient) {
        this.webClient = inventoryWebClient;
    }

    public String reduceStock(Long productId, Integer quantity) {

        return webClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/inventory/{productId}/reduce")
                        .queryParam("quantity", quantity)
                        .build(productId))
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
