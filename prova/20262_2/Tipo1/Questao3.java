public class Questao3 {

    public int somaPares(int n) {

        // Caso base: não existem números pares positivos até zero.
        if (n <= 0) {
            return 0;
        }
    
        // Se n for par, soma n ao resultado da chamada recursiva.
        if (n % 2 == 0) {
            return n + somaPares(n - 1);
        }
    
        // Se n for ímpar, ignora n e continua a recursão.
        return somaPares(n - 1);

        //Outra forma de fazer mais simples, talvez
        //return (n % 2 == 0 ? n : 0) + somaPares(n - 1);
    }

    public static void main(String[] args) {
        Questao3 q3 = new Questao3();
        IO.println(q3.somaPares(6));
    }
}
