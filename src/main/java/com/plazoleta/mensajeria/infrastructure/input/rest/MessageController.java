package com.plazoleta.mensajeria.infrastructure.input.rest;

import com.plazoleta.mensajeria.application.dto.SendSmsRequest;
import com.plazoleta.mensajeria.application.handler.SmsHandler;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/messages")
public class MessageController {

    private final SmsHandler smsHandler;

    public MessageController(SmsHandler smsHandler) {
        this.smsHandler = smsHandler;
    }

    @PostMapping
    public ResponseEntity<Void> send(@Valid @RequestBody SendSmsRequest request) {
        smsHandler.send(request);
        return ResponseEntity.accepted().build();
    }
}
