import java.util.List;

public class Bombeiros {

    private final CentralDeAlertas central;

    public Bombeiros() {
        central = CentralDeAlertas.getInstancia();
    }

    public void enviarAlerta(String mensagem) {
        central.enviarAlerta("Bombeiros", mensagem);
    }

    public void listarAlertas() {
        List<String> alertas = central.getAlertas();

        System.out.println("=== Alertas visualizados pelos Bombeiros ===");

        for (String alerta : alertas) {
            System.out.println(alerta);
        }
    }
}