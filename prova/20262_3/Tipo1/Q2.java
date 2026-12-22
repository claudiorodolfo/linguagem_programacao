class Boletim {
    private Double nota1;
    private Double nota2;
    private Double nota3;
    private int quantidade;

    public void adicionarNota(String valor) {
        if (quantidade >= 3) {
            System.out.println("Não há mais espaço para notas.");
            return;
        }
        try {
            // AUTOBOXING: o double retornado vira Double
            Double nota = Double.parseDouble(valor);

            // UNBOXING: Double comparado com números primitivos
            if (!(nota >= 0 && nota <= 10)) {
                System.out.println("A nota deve estar entre 0 e 10.");
                return;
            }
            if (quantidade == 0) nota1 = nota;
            else if (quantidade == 1) nota2 = nota;
            else nota3 = nota;
            quantidade++;
        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("Entrada inválida: " + valor);
        }
    }

    private double obterNota(int i) {
        if (i == 0) return nota1; // UNBOXING
        if (i == 1) return nota2; // UNBOXING
        return nota3;             // UNBOXING
    }

    public double calcularMedia() {
        if (quantidade == 0) return 0;
        double soma = 0;
        for (int i = 0; i < quantidade; i++) soma += obterNota(i);
        return soma / quantidade;
    }

    public double obterMaiorNota() {
        if (quantidade == 0) return 0;
        double maior = obterNota(0);
        for (int i = 1; i < quantidade; i++) maior = Math.max(maior, obterNota(i));
        return maior;
    }

    public double obterMenorNota() {
        if (quantidade == 0) return 0;
        double menor = obterNota(0);
        for (int i = 1; i < quantidade; i++) menor = Math.min(menor, obterNota(i));
        return menor;
    }

    public void exibirNotas() {
        for (int i = 0; i < quantidade; i++) {
            System.out.println("Nota " + (i + 1) + ": " + obterNota(i));
        }
    }
}

public class Q2 {
    public static void main(String[] args) {
        Boletim b = new Boletim();
        b.adicionarNota("7.5");
        b.adicionarNota("9.0");
        b.adicionarNota("6.0");

        b.exibirNotas();
        System.out.println("Média: " + b.calcularMedia());   // 7.5
        System.out.println("Maior: " + b.obterMaiorNota());  // 9.0
        System.out.println("Menor: " + b.obterMenorNota());  // 6.0
    }
}
