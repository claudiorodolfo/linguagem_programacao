class Loja {
    private String nome;
    private String cidade;

    public Loja(String nome, String cidade) {
        this.nome = nome;
        this.cidade = cidade;
    }

    static class PoliticaPadrao {
        static final String HORARIO_ABERTURA = "08:00";
        static final double PERCENTUAL_DESCONTO = 10.0;
    }

    class Funcionario {
        private String nome;

        public Funcionario(String nome) {
            this.nome = nome;
        }

        public void exibirResumo() {
            System.out.println("Funcionário: " + this.nome);
            System.out.println("Loja: " + Loja.this.nome);
        }
    }
}

public class Q1 {
    public static void main(String[] args) {
        System.out.println(Loja.PoliticaPadrao.HORARIO_ABERTURA);
        System.out.println(Loja.PoliticaPadrao.PERCENTUAL_DESCONTO);

        Loja loja = new Loja("Loja Centro", "Vitória da Conquista");
        Loja.Funcionario f = loja.new Funcionario("João");
        f.exibirResumo();
    }
}
