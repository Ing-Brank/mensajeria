package com.plazoleta.mensajeria.infrastructure.config;

import com.plazoleta.mensajeria.domain.api.ISmsServicePort;
import com.plazoleta.mensajeria.domain.spi.ISmsSenderPort;
import com.plazoleta.mensajeria.domain.usecase.SmsUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public ISmsServicePort smsServicePort(ISmsSenderPort smsSenderPort) {
        return new SmsUseCase(smsSenderPort);
    }
}
