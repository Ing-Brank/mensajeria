package com.plazoleta.mensajeria.domain.spi;

/** Puerto de salida: cada proveedor (log, Twilio, SNS...) lo implementa. */
public interface ISmsSenderPort {

    void send(String phone, String message);
}
