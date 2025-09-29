public class Vehiculo {
    private String placa;
    private Marca marca;
    private Linea linea;
    private int año;
    private double valorComercial;
    private boolean esServicioPublico;

    public Vehiculo(String placa, Marca marca, Linea linea, int año,
                    double valorComercial, boolean esServicioPublico) {
        this.placa = placa;
        this.marca = marca;
        this.linea = linea;
        this.año = año;
        this.valorComercial = valorComercial;
        this.esServicioPublico = esServicioPublico;
    }

    @Override
    public String toString() {
        return marca.getNombre() + " " + linea.getNombre() + " " + año + " - Placa: " + placa;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public Marca getMarca() { return marca; }
    public void setMarca(Marca marca) { this.marca = marca; }
    public Linea getLinea() { return linea; }
    public void setLinea(Linea linea) { this.linea = linea; }
    public int getAño() { return año; }
    public void setAño(int año) { this.año = año; }
    public double getValorComercial() { return valorComercial; }
    public void setValorComercial(double valorComercial) { this.valorComercial = valorComercial; }
    public boolean isEsServicioPublico() { return esServicioPublico; }
    public void setEsServicioPublico(boolean esServicioPublico) { this.esServicioPublico = esServicioPublico; }
}