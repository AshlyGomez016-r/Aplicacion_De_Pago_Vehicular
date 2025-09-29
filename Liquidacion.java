public class Liquidacion {
    private Vehiculo vehiculo;
    private double descuentoProntoPago;
    private double descuentoTrasladoCuenta;
    private boolean aplicaServicioPublico;
    private double valorTotal;
    private double valorImpuesto;
    private double valorBase;

    public Liquidacion(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
        this.valorBase = vehiculo.getValorComercial();
    }

    public double getTotalDescuentos() {
        return descuentoProntoPago + descuentoTrasladoCuenta +
                (aplicaServicioPublico ? 50000 : 0);
    }

    public Vehiculo getVehiculo() { return vehiculo; }
    public void setVehiculo(Vehiculo vehiculo) { this.vehiculo = vehiculo; }
    public double getDescuentoProntoPago() { return descuentoProntoPago; }
    public void setDescuentoProntoPago(double descuentoProntoPago) { this.descuentoProntoPago = descuentoProntoPago; }
    public double getDescuentoTrasladoCuenta() { return descuentoTrasladoCuenta; }
    public void setDescuentoTrasladoCuenta(double descuentoTrasladoCuenta) { this.descuentoTrasladoCuenta = descuentoTrasladoCuenta; }
    public boolean isAplicaServicioPublico() { return aplicaServicioPublico; }
    public void setAplicaServicioPublico(boolean aplicaServicioPublico) { this.aplicaServicioPublico = aplicaServicioPublico; }
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public double getValorImpuesto() { return valorImpuesto; }
    public void setValorImpuesto(double valorImpuesto) { this.valorImpuesto = valorImpuesto; }
    public double getValorBase() { return valorBase; }
    public void setValorBase(double valorBase) { this.valorBase = valorBase; }
}
