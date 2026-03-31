package com.padrao.factorymethod;

public class NotificacaoFactory {

    public static Notificacao obterNotificacao(String servico) {
        Class classe = null;
        Object objeto = null;

        try {
            classe = Class.forName("com.padrao.factorymethod.Notificacao" + servico);
            objeto = classe.newInstance();
        } catch (Exception e) {
            throw new IllegalArgumentException("Notificação inexistente");
        }
        if (!(objeto instanceof Notificacao)) {
            throw new IllegalArgumentException("Notificação inválida");
        }
        return (Notificacao) objeto;
    }
}
