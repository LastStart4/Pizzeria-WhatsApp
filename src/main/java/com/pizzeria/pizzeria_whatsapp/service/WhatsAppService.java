package com.pizzeria.pizzeria_whatsapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class WhatsAppService {

    private final RestClient restClient;
    private final String phoneNumberId;
    private final String accessToken;

    public WhatsAppService(
            @Value("${whatsapp.access-token:}") String accessToken,
            @Value("${whatsapp.phone-number-id:}") String phoneNumberId,
            @Value("${whatsapp.api-version:v22.0}") String apiVersion) {

        this.accessToken = accessToken;
        this.phoneNumberId = phoneNumberId;
        this.restClient = RestClient.builder()
                .baseUrl("https://graph.facebook.com/" + apiVersion)
                .defaultHeader("Authorization", "Bearer " + accessToken)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }

    public void enviarMensaje(String telefono, String texto) {
        if (accessToken.isBlank() || phoneNumberId.isBlank()) {
            throw new IllegalStateException(
                    "WHATSAPP_ACCESS_TOKEN o WHATSAPP_PHONE_NUMBER_ID no están configuradas"
            );
        }

        Map<String, Object> body = Map.of(
                "messaging_product", "whatsapp",
                "to", telefono,
                "type", "text",
                "text", Map.of("body", texto)
        );

        restClient.post()
                .uri("/" + phoneNumberId + "/messages")
                .body(body)
                .retrieve()
                .toBodilessEntity();
    }
}
