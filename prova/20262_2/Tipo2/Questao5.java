interface Pagavel {

    void pagar(double valor);
}


class PagamentoPix implements Pagavel {

    public void pagar(double valor) {
        IO.println("Pagamento de R$ %.2f realizado via PIX".formatted(
            valor
        ));
    }
}


class PagamentoCartao implements Pagavel {

    public void pagar(double valor) {
        IO.println("Pagamento de R$ %.2f realizado com cartão de crédito".formatted(
            valor
        ));
    }
}


public class Questao5 {

    public static void main(String[] args) {
        Pagavel pix = new PagamentoPix();
        Pagavel cartao = new PagamentoCartao();

        Pagavel[] pagamentos = { pix, cartao };

        for (Pagavel pagamento : pagamentos) {
            pagamento.pagar(150.00);
        }
    }
}
