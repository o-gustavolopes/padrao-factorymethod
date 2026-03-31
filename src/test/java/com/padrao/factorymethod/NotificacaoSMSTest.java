package com.padrao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificacaoSMSTest {

    @Test
    void deveEnviarNotificacaoSMS() {
        Notificacao notificacao = NotificacaoFactory.obterNotificacao("SMS");
        assertEquals("Enviando SMS", notificacao.enviar());
    }

}