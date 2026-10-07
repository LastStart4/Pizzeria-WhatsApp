
package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.dto.InterpretacionMensajeResponse;
import com.pizzeria.pizzeria_whatsapp.service.OpenAIService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/openai")
public class OpenAIController {

    private final OpenAIService openAIService;

    public OpenAIController(OpenAIService openAIService) {
        this.openAIService = openAIService;
    }

    @PostMapping("/prueba")
    public InterpretacionMensajeResponse prueba(
            @RequestBody String mensaje) {

        return openAIService.interpretarMensaje(mensaje);
    }
}

