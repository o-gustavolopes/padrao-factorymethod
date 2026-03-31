package com.padrao.factorymethod;

public class NotificacaoSMS implements Notificacao{

    @Override
    public String enviar() {
        return "Enviando SMS";
    }
}
