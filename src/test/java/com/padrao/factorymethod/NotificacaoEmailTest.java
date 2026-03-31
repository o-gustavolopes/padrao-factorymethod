package com.padrao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificacaoEmailTest {

    @Test
    void deveEnviarNotificacaoEmail() {
        Notificacao notificacao = NotificacaoFactory.obterNotificacao("Email");
        assertEquals("Enviando EMAIL", notificacao.enviar());
    }
}