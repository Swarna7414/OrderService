package com.microservice.Order.Service.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SupportRequest {

    @NotBlank
    @Pattern(regexp = "PREMIUM|STANDARD")
    private String customerType;

    @NotBlank
    @Pattern(regexp = "DELIVERY_DELAY|REFUND|RETURN|PRODUCT_QUESTION")
    private String issueCategory;

    @NotBlank
    @Size(max = 40)
    private String orderId;

    @NotBlank
    @Size(max = 1500)
    private String customerMessage;

}