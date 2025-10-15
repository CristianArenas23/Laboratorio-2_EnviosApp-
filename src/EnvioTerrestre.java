public class EnvioTerrestre extends Envio {
    private static final double TARIFA_POR_KM = 1500.0;
    private static final double RECARGO_POR_KG = 2000.0;

    public EnvioTerrestre(String cliente, String codigo, double pesoKg, double distanciaKm) {
        super(cliente, codigo, pesoKg, distanciaKm);
    }

    @Override
    public double calcularTarifa() {
        return getDistanciaKm() * TARIFA_POR_KM + getPesoKg() * RECARGO_POR_KG;
    }

    @Override
    protected String getTipo() {
        return "Terrestre";
    }
}

