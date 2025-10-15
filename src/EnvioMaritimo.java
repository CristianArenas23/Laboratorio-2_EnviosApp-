public class EnvioMaritimo extends Envio {
    private static final double TARIFA_POR_KM = 800.0;
    private static final double RECARGO_POR_KG = 1000.0;

    public EnvioMaritimo(String cliente, String codigo, double pesoKg, double distanciaKm) {
        super(cliente, codigo, pesoKg, distanciaKm);
    }

    @Override
    public double calcularTarifa() {
        return getDistanciaKm() * TARIFA_POR_KM + getPesoKg() * RECARGO_POR_KG;
    }

    @Override
    protected String getTipo() {
        return "Marítimo";
    }
}

    

