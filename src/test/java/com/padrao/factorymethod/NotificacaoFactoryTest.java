package com.padrao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificacaoFactoryTest {

    @Test
    void deveRetornarExcecaoParaNotificacaoInexistente() {
        try {
            Notificacao notificacao = NotificacaoFactory.obterNotificacao("Whatsapp");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Notificação inexistente", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaNotificacaoInvalida() {
        try {
            Notificacao notificacao = NotificacaoFactory.obterNotificacao("Sistema");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Notificação inválida", e.getMessage());
        }
    }
}