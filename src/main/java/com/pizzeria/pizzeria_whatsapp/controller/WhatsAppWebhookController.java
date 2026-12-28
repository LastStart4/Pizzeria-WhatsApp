package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.service.ConversacionService;
import com.pizzeria.pizzeria_whatsapp.service.WhatsAppService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

@RestController
@RequestMapping("/api/whatsapp")
public class WhatsAppWebhookController {

    private final String verifyToken;
    private final ConversacionService conversacionService;
    private final WhatsAppService whatsAppService;
    private final String appSecret;
    private final JsonMapper jsonMapper;

    public WhatsAppWebhookController(
            @Value("${whatsapp.verify-token:}") String verifyToken,
            ConversacionService conversacionService,
            WhatsAppService whatsAppService,
            @Value("${whatsapp.app-secret:}") String appSecret,
            JsonMapper jsonMapper) {
        this.verifyToken = verifyToken;
        this.conversacionService = conversacionService;
        this.whatsAppService = whatsAppService;
        this.appSecret = appSecret;
        this.jsonMapper = jsonMapper;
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
    public ResponseEntity<String> recibir(
            HttpServletRequest request,
            @RequestHeader(value = "X-Hub-Signature-256", required = false)
            String signature) throws Exception {

        if (appSecret == null || appSecret.isBlank()) {
            return ResponseEntity.status(503).body(
                    "WHATSAPP_APP_SECRET no está configurada");
        }

        byte[] body = request.getInputStream().readAllBytes();
        if (!firmaValida(signature, body)) {
            return ResponseEntity.status(403).body("Firma inválida");
        }

        JsonNode payload = jsonMapper.readTree(body);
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

    private boolean firmaValida(String signature, byte[] body) {
        if (signature == null || !signature.startsWith("sha256=")) {
            return false;
        }

        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(
                    appSecret.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256"));
            String expected = "sha256=" + HexFormat.of()
                    .formatHex(mac.doFinal(body));

            return MessageDigest.isEqual(
                    expected.getBytes(StandardCharsets.UTF_8),
                    signature.getBytes(StandardCharsets.UTF_8));
        } catch (Exception exception) {
            return false;
        }
    }
}
