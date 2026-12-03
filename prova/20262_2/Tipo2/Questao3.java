public class Questao3 {

    public int produtoPares(int n) {
        if (n < 2) {
            return 1;
        }

        int fator = 1;

        if (n % 2 == 0) {
            fator = n;
        }

        return fator * produtoPares(n - 1);
    }

    public static void main(String[] args) {
        Questao3 q3 = new Questao3();
        System.out.println(q3.produtoPares(6));
    }
}
