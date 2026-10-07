
package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.dto.InterpretacionMensajeResponse;
import com.pizzeria.pizzeria_whatsapp.dto.MensajeRequest;
import com.pizzeria.pizzeria_whatsapp.service.ConversacionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/conversacion")
public class ConversacionController {

    private final ConversacionService conversacionService;

    public ConversacionController(
            ConversacionService conversacionService) {

        this.conversacionService = conversacionService;
    }

    @PostMapping("/mensaje")
    public InterpretacionMensajeResponse recibirMensaje(
            @RequestBody MensajeRequest request) {

        return conversacionService.interpretarMensaje(
                request.getTelefono(),
                request.getMensaje()
        );
    }
}
