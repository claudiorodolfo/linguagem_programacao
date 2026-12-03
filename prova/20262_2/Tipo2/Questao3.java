public class Questao3 {

    public int multiplicaPares(int n) {

        // Caso base: não existem números pares positivos até zero.
        if (n <= 0) {
            return 1;
        }
    
        // Se n for par, multiplica pelo resultado da chamada recursiva.
        if (n % 2 == 0) {
            return n * multiplicaPares(n - 1);
        }
    
        // Se n for ímpar, ignora n e continua a recursão.
        return multiplicaPares(n - 1);

        //Outra forma de fazer mais simples, talvez
        //return (n % 2 == 0 ? n : 1) * multiplicaPares(n - 1);
    }

    public static void main(String[] args) {
        Questao3 q3 = new Questao3();
        IO.println(q3.multiplicaPares(6));
    }
}
