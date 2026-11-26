package com.plazoleta.mensajeria.domain.usecase;

import com.plazoleta.mensajeria.domain.exception.DomainException;
import com.plazoleta.mensajeria.domain.spi.ISmsSenderPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class SmsUseCaseTest {

    @Mock
    private ISmsSenderPort smsSenderPort;

    @InjectMocks
    private SmsUseCase useCase;

    @Test
    void send_ok_delegatesToSender() {
        useCase.send("+573001112233", "Tu PIN es 123456");

        verify(smsSenderPort).send("+573001112233", "Tu PIN es 123456");
    }

    @Test
    void send_blankPhone_throwsDomainException() {
        assertThrows(DomainException.class, () -> useCase.send(" ", "Hola"));
        verify(smsSenderPort, never()).send(any(), any());
    }

    @Test
    void send_blankMessage_throwsDomainException() {
        assertThrows(DomainException.class, () -> useCase.send("+573001112233", ""));
        verify(smsSenderPort, never()).send(any(), any());
    }
}
