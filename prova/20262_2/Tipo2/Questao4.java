abstract class Veiculo {

    private String modelo;
    private double valorBaseDiaria;

    public Veiculo(String modelo, double valorBaseDiaria) {
        this.modelo = modelo;
        this.valorBaseDiaria = valorBaseDiaria;
    }

    public abstract double calcularDiaria();

    public String getModelo() {
        return modelo;
    }

    protected double getValorBaseDiaria() {
        return valorBaseDiaria;
    }
}


class Carro extends Veiculo {

    public Carro(String modelo, double valorBaseDiaria) {
        super(modelo, valorBaseDiaria);
    }

    public double calcularDiaria() {
        return getValorBaseDiaria() * 1.20;
    }
}


class Motocicleta extends Veiculo {

    public Motocicleta(String modelo, double valorBaseDiaria) {
        super(modelo, valorBaseDiaria);
    }

    public double calcularDiaria() {
        return getValorBaseDiaria() * 1.10;
    }
}


public class Questao4 {

    public static void main(String[] args) {
        Veiculo carro = new Carro("Onix", 100.00);
        Veiculo motocicleta = new Motocicleta("CG 160", 50.00);

        Veiculo[] veiculos = { carro, motocicleta };

        for (Veiculo veiculo : veiculos) {
            System.out.printf(
                "%s: R$ %.2f%n",
                veiculo.getModelo(),
                veiculo.calcularDiaria()
            );
        }
    }
}
