import java.util.List;

public class Policia {

    private final CentralDeAlertas central;

    public Policia() {
        central = CentralDeAlertas.getInstancia();
    }

    public void enviarAlerta(String mensagem) {
        central.enviarAlerta("Polícia", mensagem);
    }

    public void listarAlertas() {
        List<String> alertas = central.getAlertas();

        System.out.println("=== Alertas visualizados pela Polícia ===");

        for (String alerta : alertas) {
            System.out.println(alerta);
        }
    }
}