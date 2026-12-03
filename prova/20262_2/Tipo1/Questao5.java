interface Controlavel {

    void ligar();
    
    void desligar();
}


class Televisao implements Controlavel {

    public void ligar() {
        IO.println("Televisão ligada");
    }

    public void desligar() {
        IO.println("Televisão desligada");
    }
}


class ArCondicionado implements Controlavel {

    public void ligar() {
        IO.println("Ar-condicionado ligado");
    }

    public void desligar() {
        IO.println("Ar-condicionado desligado");
    }
}


public class Questao5 {

    public static void main(String[] args) {
        Controlavel televisao = new Televisao();
        Controlavel arCondicionado = new ArCondicionado();

        Controlavel[] dispositivos = { televisao, arCondicionado };

        for (Controlavel dispositivo : dispositivos) {
            dispositivo.ligar();
            dispositivo.desligar();
        }
    }
}
