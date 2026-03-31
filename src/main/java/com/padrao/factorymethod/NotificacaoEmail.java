package com.padrao.factorymethod;

public class NotificacaoEmail implements Notificacao{

    @Override
    public String enviar() {
        return "Enviando EMAIL";
    }
}
