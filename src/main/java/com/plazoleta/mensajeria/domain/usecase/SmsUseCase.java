package com.plazoleta.mensajeria.domain.usecase;

import com.plazoleta.mensajeria.domain.api.ISmsServicePort;
import com.plazoleta.mensajeria.domain.exception.DomainException;
import com.plazoleta.mensajeria.domain.spi.ISmsSenderPort;

public class SmsUseCase implements ISmsServicePort {

    private final ISmsSenderPort smsSenderPort;

    public SmsUseCase(ISmsSenderPort smsSenderPort) {
        this.smsSenderPort = smsSenderPort;
    }

    @Override
    public void send(String phone, String message) {
        if (phone == null || phone.isBlank()) {
            throw new DomainException("El celular de destino es obligatorio");
        }
        if (message == null || message.isBlank()) {
            throw new DomainException("El mensaje es obligatorio");
        }
        smsSenderPort.send(phone, message);
    }
}
