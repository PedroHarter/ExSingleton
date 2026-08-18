import java.util.ArrayList;
import java.util.List;

public class CentralDeAlertas {

    private static CentralDeAlertas instancia;

    private final List<String> mensagens = new ArrayList<>();

    // Construtor privado impede a criação com new fora da classe
    private CentralDeAlertas() {
    }

    // Retorna sempre a mesma instância
    public static synchronized CentralDeAlertas getInstancia() {
        if (instancia == null) {
            instancia = new CentralDeAlertas();
        }

        return instancia;
    }

    // synchronized evita alterações simultâneas na lista
    public synchronized void enviarAlerta(String orgao, String mensagem) {
        mensagens.add("[" + orgao + "] " + mensagem);
    }

    // Retorna uma cópia para proteger a lista original
    public synchronized List<String> getAlertas() {
        return new ArrayList<>(mensagens);
    }
}