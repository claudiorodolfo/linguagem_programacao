abstract class Funcionario {

    private String nome;
    private double salarioBase;

    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularRemuneracao();

    public String getNome() {
        return nome;
    }

    protected double getSalarioBase() {
        return salarioBase;
    }
}


class FuncionarioAdministrativo extends Funcionario {

    public FuncionarioAdministrativo(String nome, double salarioBase) {
        super(nome, salarioBase);
    }

    public double calcularRemuneracao() {
        return getSalarioBase();
    }
}


class FuncionarioVendedor extends Funcionario {

    private double totalVendas;

    public FuncionarioVendedor(String nome, double salarioBase,
                                double totalVendas) {
        super(nome, salarioBase);
        this.totalVendas = totalVendas;
    }

    public double calcularRemuneracao() {
        return getSalarioBase() + (totalVendas * 0.05);
    }
}


public class Questao4 {

    public static void main(String[] args) {
        Funcionario administrativo =
            new FuncionarioAdministrativo("Ana", 3000.00);

        Funcionario vendedor =
            new FuncionarioVendedor("Bruno", 2000.00, 10000.00);

        Funcionario[] funcionarios = { administrativo, vendedor };

        for (Funcionario funcionario : funcionarios) {
            System.out.printf(
                "%s: R$ %.2f%n",
                funcionario.getNome(),
                funcionario.calcularRemuneracao()
            );
        }
    }
}
