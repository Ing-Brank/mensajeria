package com.plazoleta.mensajeria.infrastructure.output.sms;

import com.plazoleta.mensajeria.domain.spi.ISmsSenderPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/** Simula el envío: imprime el SMS en la consola. Es el proveedor por defecto. */
@Component
@ConditionalOnProperty(name = "sms.provider", havingValue = "log", matchIfMissing = true)
public class LogSmsAdapter implements ISmsSenderPort {

    private static final Logger log = LoggerFactory.getLogger(LogSmsAdapter.class);

    @Override
    public void send(String phone, String message) {
        log.info("[SMS SIMULADO] Para: {} | Mensaje: {}", phone, message);
    }
}
