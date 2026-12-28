
package com.pizzeria.pizzeria_whatsapp.service;

import com.pizzeria.pizzeria_whatsapp.dto.InterpretacionMensajeResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.util.Map;

@Service
public class OpenAIService {

    private final RestClient restClient;
    private final JsonMapper objectMapper;
    private final String apiKey;
    private final String model;

    public OpenAIService(
            @Value("${openai.api-key}") String apiKey,
            @Value("${openai.model:gpt-4o-mini}") String model,
            JsonMapper objectMapper) {

        this.apiKey = apiKey;
        this.model = model;
        this.restClient = RestClient.builder()
                .baseUrl("https://api.openai.com/v1")
                .defaultHeader(
                        "Authorization",
                        "Bearer " + apiKey
                )
                .defaultHeader(
                        "Content-Type",
                        "application/json"
                )
                .build();

        this.objectMapper = objectMapper;
    }

    public InterpretacionMensajeResponse interpretarMensaje(String mensaje) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                    "OPENAI_API_KEY no está configurada"
            );
        }

        Map<String, Object> schema = Map.of(
                "type", "object",
                "properties", Map.of(
                        "intencion", Map.of(
                                "type", "string",
                                "enum", java.util.List.of(
                                        "AGREGAR_PRODUCTO",
                                        "SALUDO",
                                        "CONSULTAR_MENU",
                                        "CONSULTAR_PEDIDO",
                                        "CANCELAR_PEDIDO",
                                        "CONFIRMAR_PEDIDO"
                                )
                        ),
                        "producto", Map.of(
                                "type", "string"
                        ),
                        "segundoProducto", Map.of(
                                "type", "string"
                        ),
                        "presentacion", Map.of(
                                "type", "string"
                        ),
                        "cantidad", Map.of(
                                "type", "integer"
                        )
                ),
                "required", java.util.List.of(
                        "intencion",
                        "producto",
                        "segundoProducto",
                        "presentacion",
                        "cantidad"
                ),
                "additionalProperties", false
        );

        Map<String, Object> formato = Map.of(
                "type", "json_schema",
                "name", "interpretacion_pedido",
                "strict", true,
                "schema", schema
        );

        Map<String, Object> text = Map.of(
                "format", formato
        );

        Map<String, Object> request = Map.of(
                "model", model,
                "input", mensaje,
                "instructions",
                "Interpreta el mensaje de un cliente de una pizzeria. " +
                "Identifica la intención, el producto, la presentación y la cantidad. " +
                "No inventes precios ni información que no aparezca en el mensaje.",
                "text", text
        );

        String respuesta = restClient.post()
                .uri("/responses")
                .body(request)
                .retrieve()
                .body(String.class);

        try {
            JsonNode json = objectMapper.readTree(respuesta);

            for (JsonNode output : json.path("output")) {

                if ("message".equals(output.path("type").asString())) {

                    for (JsonNode content : output.path("content")) {

                        if ("output_text".equals(
                                content.path("type").asString())) {

                            String texto = content
                                    .path("text")
                                    .asString();

                            return objectMapper.readValue(
                                    texto,
                                    InterpretacionMensajeResponse.class
                            );
                        }
                    }
                }
            }

            throw new IllegalStateException(
                    "OpenAI no devolvió un mensaje de texto"
            );

        } catch (Exception e) {
            throw new IllegalStateException(
                    "No se pudo interpretar la respuesta de OpenAI",
                    e
            );
        }
    }
}
