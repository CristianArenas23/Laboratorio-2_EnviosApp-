
public class EnvioAereo extends Envio {
    private static final double TARIFA_POR_KM = 5000.0;
    private static final double RECARGO_POR_KG = 4000.0;

    public EnvioAereo(String cliente, String codigo, double pesoKg, double distanciaKm) {
        super(cliente, codigo, pesoKg, distanciaKm);
    }

    @Override
    public double calcularTarifa() {
        return getDistanciaKm() * TARIFA_POR_KM + getPesoKg() * RECARGO_POR_KG;
    }

    @Override
    protected String getTipo() {
        return "Aéreo";
    }
}
    

