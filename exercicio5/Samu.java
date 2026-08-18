import java.util.List;

public class Samu {

    private final CentralDeAlertas central;

    public Samu() {
        central = CentralDeAlertas.getInstancia();
    }

    public void enviarAlerta(String mensagem) {
        central.enviarAlerta("SAMU", mensagem);
    }

    public void listarAlertas() {
        List<String> alertas = central.getAlertas();

        System.out.println("=== Alertas visualizados pelo SAMU ===");

        for (String alerta : alertas) {
            System.out.println(alerta);
        }
    }
}