
import java.text.DecimalFormat;

public abstract class Envio {
    private String cliente;
    private String codigo;
    private double pesoKg;
    private double distanciaKm;

    public Envio(String cliente, String codigo, double pesoKg, double distanciaKm) {
        this.cliente = cliente;
        this.codigo = codigo;
        this.pesoKg = pesoKg;
        this.distanciaKm = distanciaKm;
    }

    
    public abstract double calcularTarifa();

    
    public String[] toRow() {
        DecimalFormat df = new DecimalFormat("#.##");
        return new String[] {
            codigo,
            cliente,
            this.getTipo(),
            df.format(pesoKg),
            df.format(distanciaKm),
            df.format(calcularTarifa())
        };
    }


    protected abstract String getTipo();

    
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public double getPesoKg() { return pesoKg; }
    public void setPesoKg(double pesoKg) { this.pesoKg = pesoKg; }

    public double getDistanciaKm() { return distanciaKm; }
    public void setDistanciaKm(double distanciaKm) { this.distanciaKm = distanciaKm; }
}
