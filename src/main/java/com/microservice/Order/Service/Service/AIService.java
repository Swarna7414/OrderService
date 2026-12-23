package com.microservice.Order.Service.Service;

import com.microservice.Order.Service.DTO.SupportRequest;
import com.microservice.Order.Service.DTO.SupportResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AIService {

    private final ChatClient chatClient;

    public AIService(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    public SupportResponse getResponseFromAI(SupportRequest supportRequest){
        String promptPath = selectPromtpath(supportRequest.getIssueCategory());

        PromptTemplate promptTemplate = new PromptTemplate(new ClassPathResource(promptPath));

        Map<String, Object> variables = buildPromptVariables(supportRequest);

        var prompt = promptTemplate.create(variables);

        String response = chatClient.prompt(prompt).call().content();

        return new SupportResponse(supportRequest.getOrderId(), supportRequest.getIssueCategory(), response);
    }

    private Map<String, Object> buildPromptVariables(SupportRequest request) {
        return switch (request.getIssueCategory()) {

            case "DELIVERY_DELAY" -> Map.of(
                    "customerType", request.getCustomerType(),
                    "orderId", request.getOrderId(),
                    "customerMessage", request.getCustomerMessage()
            );

            case "REFUND", "RETURN" -> Map.of(
                    "customerType", request.getCustomerType(),
                    "orderId", request.getOrderId(),
                    "refundReason", request.getCustomerMessage(),
                    "customerMessage", request.getCustomerMessage()
            );

            case "PRODUCT_QUESTION" -> Map.of(
                    "productName", "Not provided",
                    "productCategory", "Not provided",
                    "customerType", request.getCustomerType(),
                    "customerMessage", request.getCustomerMessage()
            );

            default -> throw new IllegalArgumentException(
                    "Unsupported issue category: "
                            + request.getIssueCategory()
            );
        };
    }

    private String selectPromtpath(String issueCategory) {
        return switch (issueCategory) {
            case "DELIVERY_DELAY" -> "prompts/delivery-support.st";

            case "REFUND" -> "prompts/refund-support.st";

            case "RETURN" -> "prompts/refund-support.st";

            case "PRODUCT_QUESTION" -> "prompts/product-support.st";

            default -> throw new IllegalArgumentException("Unsupported issue category:" + issueCategory);
        };
    }


}