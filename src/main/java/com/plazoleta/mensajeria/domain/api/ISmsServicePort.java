package com.plazoleta.mensajeria.domain.api;

public interface ISmsServicePort {

    void send(String phone, String message);
}
