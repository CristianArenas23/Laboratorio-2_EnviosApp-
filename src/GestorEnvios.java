import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class GestorEnvios {
    private final List<Envio> envios = new ArrayList<>();

    
    public boolean agregarEnvio(Envio envio) {
        if (existeCodigo(envio.getCodigo())) return false;
        envios.add(envio);
        return true;
    }

    
    public boolean retirarEnvio(String codigo) {
        return envios.removeIf(e -> e.getCodigo().equals(codigo));
    }

    public Optional<Envio> buscarPorCodigo(String codigo) {
        return envios.stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
    }

    
    public List<Envio> listarEnvios() {
        return Collections.unmodifiableList(new ArrayList<>(envios));
    }

    
    private boolean existeCodigo(String codigo) {
        return envios.stream().anyMatch(e -> e.getCodigo().equals(codigo));
    }
}



    

