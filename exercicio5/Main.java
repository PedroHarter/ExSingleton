public class Main {

    public static void main(String[] args) {

        Policia policia = new Policia();
        Bombeiros bombeiros = new Bombeiros();
        Samu samu = new Samu();

        policia.enviarAlerta("Assalto registrado no centro da cidade.");
        bombeiros.enviarAlerta("Incêndio em uma residência.");
        samu.enviarAlerta("Acidente de trânsito com vítimas.");

        System.out.println();

        // Dois órgãos diferentes acessando o mesmo histórico
        policia.listarAlertas();

        System.out.println();

        bombeiros.listarAlertas();

        System.out.println();

        // Comprovando que a instância é a mesma
        CentralDeAlertas central1 = CentralDeAlertas.getInstancia();
        CentralDeAlertas central2 = CentralDeAlertas.getInstancia();

        System.out.println("HashCode central 1: " + central1.hashCode());
        System.out.println("HashCode central 2: " + central2.hashCode());

        System.out.println(
                "É a mesma instância? " + (central1 == central2)
        );
    }
}