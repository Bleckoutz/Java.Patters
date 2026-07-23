
interface FormaPagamento {
    void pagar(double valor);
}

class PagamentoPix implements FormaPagamento {
    public void pagar(double valor) {
        System.out.println("Pagamento via PIX realizado!");
    }
}

class Logger {
    private static Logger instancia;
    private Logger() {}
    public static Logger getInstancia() {
        if (instancia == null) instancia = new Logger();
        return instancia;
    }
    public void log(String msg) { System.out.println("[LOG]: " + msg); }
}

interface Notificacao {
    void enviar(String msg);
}

class NotificacaoEmail implements Notificacao {
    public void enviar(String msg) { System.out.println("Email: " + msg); }
}

class NotificacaoFactory {
    public static Notificacao criar(String tipo) {
        return new NotificacaoEmail();
    }
}

// unica com public
public class Main {
    public static void main(String[] args) {
        Logger.getInstancia().log("Iniciando...");
        
        FormaPagamento pagamento = new PagamentoPix();
        pagamento.pagar(100.0);
        
        Notificacao notificacao = NotificacaoFactory.criar("EMAIL");
        notificacao.enviar("Pedido aprovado!");
    }
}