interface Pagavel {

    void pagar(double valor);
}


class PagamentoPix implements Pagavel {

    public void pagar(double valor) {
        System.out.printf(
            "Pagamento de R$ %.2f realizado via PIX%n",
            valor
        );
    }
}


class PagamentoCartao implements Pagavel {

    public void pagar(double valor) {
        System.out.printf(
            "Pagamento de R$ %.2f realizado com cartão de crédito%n",
            valor
        );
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
