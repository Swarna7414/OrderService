package com.microservice.Order.Service.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SupportResponse {
    private String orderId;

    private String issueCategory;

    private String answer;
}