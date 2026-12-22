class Produto {
    private String nome;
    private Integer quantidade;
    private Double preco;

    public Produto(String nome) {
        this.nome = nome;
    }

    public void definirEstoque(int quantidade, double preco) {
        this.quantidade = quantidade; // AUTOBOXING: int -> Integer
        this.preco = preco;           // AUTOBOXING: double -> Double
    }

    public double calcularValorEstoque() {
        int q = this.quantidade; // UNBOXING: Integer -> int
        double p = this.preco;   // UNBOXING: Double -> double
        return q * p;
    }

    public void definirEstoqueTexto(String quantidade, String preco) {
        int q = Integer.parseInt(quantidade);
        double p = Double.parseDouble(preco);
        definirEstoque(q, p);
    }

    public String getNome() { return nome; }
    public Integer getQuantidade() { return quantidade; }
    public Double getPreco() { return preco; }
}

public class Q2 {
    public static void main(String[] args) {
        Produto p1 = new Produto("Teclado");
        Produto p2 = new Produto("Mouse");

        p1.definirEstoqueTexto("10", "80.50");
        p2.definirEstoqueTexto("25", "40.00");

        for (Produto p : new Produto[] {p1, p2}) {
            System.out.println("Nome: " + p.getNome());
            System.out.println("Quantidade: " + p.getQuantidade());
            System.out.println("Preço: R$ " + p.getPreco());
            System.out.println("Total: R$ " + p.calcularValorEstoque()); // 805.0 e 1000.0
        }
    }
}
