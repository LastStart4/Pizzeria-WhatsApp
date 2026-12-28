package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.service.ConversacionService;
import com.pizzeria.pizzeria_whatsapp.service.WhatsAppService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.JsonNode;

@RestController
@RequestMapping("/api/whatsapp")
public class WhatsAppWebhookController {

    private final String verifyToken;
    private final ConversacionService conversacionService;
    private final WhatsAppService whatsAppService;

    public WhatsAppWebhookController(
            @Value("${whatsapp.verify-token:}") String verifyToken,
            ConversacionService conversacionService,
            WhatsAppService whatsAppService) {
        this.verifyToken = verifyToken;
        this.conversacionService = conversacionService;
        this.whatsAppService = whatsAppService;
    }

    @GetMapping("/webhook")
    public ResponseEntity<String> verificar(
            @RequestParam("hub.mode") String mode,
            @RequestParam("hub.verify_token") String token,
            @RequestParam("hub.challenge") String challenge) {

        if ("subscribe".equals(mode)
                && verifyToken != null
                && !verifyToken.isBlank()
                && verifyToken.equals(token)) {
            return ResponseEntity.ok(challenge);
        }

        return ResponseEntity.status(403).body("Verificación fallida");
    }

    @PostMapping("/webhook")
    public ResponseEntity<String> recibir(@RequestBody JsonNode payload) {
        JsonNode entries = payload.path("entry");

        for (JsonNode entry : entries) {
            for (JsonNode change : entry.path("changes")) {
                JsonNode value = change.path("value");
                JsonNode messages = value.path("messages");

                for (JsonNode message : messages) {
                    if (!"text".equals(message.path("type").asString())) {
                        continue;
                    }

                    String telefono = message.path("from").asString();
                    String texto = message.path("text").path("body").asString();

                    try {
                        var interpretacion =
                                conversacionService.interpretarMensaje(
                                        telefono,
                                        texto
                                );
                        String respuesta = "Entendido. "
                                + interpretacion.getProducto()
                                + " " + interpretacion.getPresentacion()
                                + ", cantidad " + interpretacion.getCantidad()
                                + ".";
                        whatsAppService.enviarMensaje(telefono, respuesta);
                    } catch (Exception exception) {
                        whatsAppService.enviarMensaje(
                                telefono,
                                "No pude procesar tu pedido: "
                                        + exception.getMessage()
                        );
                    }
                }
            }
        }

        return ResponseEntity.ok("EVENT_RECEIVED");
    }
}
