class Aplicacao {
    private String nomeAplicacao;
    private String versao;

    public Aplicacao(String nomeAplicacao, String versao) {
        this.nomeAplicacao = nomeAplicacao;
        this.versao = versao;
    }

    static class ConfiguracaoPadrao {
        static final String TEMA_PADRAO = "Claro";
        static final String IDIOMA_PADRAO = "Português";
    }

    class Sessao {
        private String usuario;

        public Sessao(String usuario) {
            this.usuario = usuario;
        }

        public void exibirResumo() {
            System.out.println("Usuário: " + usuario);
            System.out.println("Aplicação: " + Aplicacao.this.nomeAplicacao);
        }
    }
}

public class Q1 {
    public static void main(String[] args) {
        System.out.println(Aplicacao.ConfiguracaoPadrao.TEMA_PADRAO);
        System.out.println(Aplicacao.ConfiguracaoPadrao.IDIOMA_PADRAO);

        Aplicacao app = new Aplicacao("SIGAA", "1.0");
        Aplicacao.Sessao sessao = app.new Sessao("Maria");
        sessao.exibirResumo();
    }
}
