interface FormaPagamento {
    void processarPagamento(double valor);
}

class PagamentoPix implements FormaPagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento via PIX: R$ " + valor);
    }
}

class PagamentoCartao implements FormaPagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento via cartão de crédito: R$ " + valor);
    }
}

class ProcessadorPagamento {
    public void executarPagamento(FormaPagamento formaPagamento, double valor) {
        formaPagamento.processarPagamento(valor);
    }
}

public class Q3 {
    public static void main(String[] args) {
        ProcessadorPagamento processador = new ProcessadorPagamento();
        FormaPagamento pix = new PagamentoPix();
        FormaPagamento cartao = new PagamentoCartao();

        processador.executarPagamento(pix, 100.0);
        processador.executarPagamento(cartao, 250.0);
    }
}
