package com.plazoleta.mensajeria.infrastructure.output.sms;

import com.plazoleta.mensajeria.domain.exception.ExternalProviderException;
import com.plazoleta.mensajeria.domain.spi.ISmsSenderPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

/** Envía SMS reales con la API REST de Twilio. Se activa con sms.provider=twilio. */
@Component
@ConditionalOnProperty(name = "sms.provider", havingValue = "twilio")
public class TwilioSmsAdapter implements ISmsSenderPort {

    private static final Logger log = LoggerFactory.getLogger(TwilioSmsAdapter.class);

    private final RestClient restClient;
    private final String accountSid;
    private final String from;

    public TwilioSmsAdapter(RestClient.Builder builder,
                            @Value("${sms.twilio.account-sid}") String accountSid,
                            @Value("${sms.twilio.auth-token}") String authToken,
                            @Value("${sms.twilio.from}") String from) {
        this.accountSid = accountSid;
        this.from = from;
        this.restClient = builder
                .baseUrl("https://api.twilio.com")
                .defaultHeaders(headers -> headers.setBasicAuth(accountSid, authToken))
                .build();
    }

    @Override
    public void send(String phone, String message) {
        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("To", phone);
        form.add("From", from);
        form.add("Body", message);
        try {
            restClient.post()
                    .uri("/2010-04-01/Accounts/{sid}/Messages.json", accountSid)
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .body(form)
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientException e) {
            log.error("Twilio rechazó el envío: {}", e.getMessage());
            throw new ExternalProviderException("No fue posible enviar el SMS");
        }
    }
}
