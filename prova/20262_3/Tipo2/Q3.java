interface Notificavel {
    void enviarNotificacao(String mensagem);
}

class NotificacaoEmail implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("E-mail: " + mensagem);
    }
}

class NotificacaoSMS implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("SMS: " + mensagem);
    }
}

class GerenciadorNotificacoes {
    public void enviar(Notificavel notificavel, String mensagem) {
        notificavel.enviarNotificacao(mensagem);
    }
}

public class Q3 {
    public static void main(String[] args) {
        GerenciadorNotificacoes gerenciador = new GerenciadorNotificacoes();
        Notificavel email = new NotificacaoEmail();
        Notificavel sms = new NotificacaoSMS();

        gerenciador.enviar(email, "Seu pedido foi aprovado.");
        gerenciador.enviar(sms, "Seu código é 1234.");
    }
}
