package com.plazoleta.mensajeria.application.handler;

import com.plazoleta.mensajeria.application.dto.SendSmsRequest;
import com.plazoleta.mensajeria.domain.api.ISmsServicePort;
import org.springframework.stereotype.Service;

@Service
public class SmsHandler {

    private final ISmsServicePort smsServicePort;

    public SmsHandler(ISmsServicePort smsServicePort) {
        this.smsServicePort = smsServicePort;
    }

    public void send(SendSmsRequest request) {
        smsServicePort.send(request.phone(), request.message());
    }
}
