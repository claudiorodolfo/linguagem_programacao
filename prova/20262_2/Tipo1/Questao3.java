public class Questao3 {

    public static int somaPares(int n) {
        if (n < 2) {
            return 0;
        }

        int parcela = 0;

        if (n % 2 == 0) {
            parcela = n;
        }

        return parcela + somaPares(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(somaPares(6));
    }
}
