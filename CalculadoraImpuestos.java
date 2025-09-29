public class CalculadoraImpuestos {
    private static final double PORCENTAJE_IMPUESTO = 0.015; // 1.5% de impuesto
    private static final double PORCENTAJE_PRONTO_PAGO = 0.05; // 5%
    private static final double PORCENTAJE_TRASLADO_CUENTA = 0.08; // 8% (mayor que pronto pago)
    private static final double DESCUENTO_SERVICIO_PUBLICO = 50000; // $50,000 fijos

    public Liquidacion calcularLiquidacion(Vehiculo vehiculo, boolean aplicaProntoPago,
                                           boolean aplicaTrasladoCuenta, boolean aplicaServicioPublico) {

        Liquidacion liquidacion = new Liquidacion(vehiculo);
        double valorTemporal = vehiculo.getValorComercial();
        double descuentoProntoPago = 0;
        double descuentoTraslado = 0;

        // 1. Aplicar descuento por pronto pago (si aplica)
        if (aplicaProntoPago) {
            descuentoProntoPago = valorTemporal * PORCENTAJE_PRONTO_PAGO;
            valorTemporal -= descuentoProntoPago;
        }

        // 2. Aplicar descuento por servicio público (si aplica)
        if (aplicaServicioPublico) {
            valorTemporal -= DESCUENTO_SERVICIO_PUBLICO;
            liquidacion.setAplicaServicioPublico(true);
        }

        // 3. Aplicar descuento por traslado de cuenta (si aplica)
        if (aplicaTrasladoCuenta) {
            descuentoTraslado = valorTemporal * PORCENTAJE_TRASLADO_CUENTA;
            valorTemporal -= descuentoTraslado;
        }

        // Calcular impuesto sobre el valor final
        double impuesto = valorTemporal * PORCENTAJE_IMPUESTO;

        // Establecer valores en la liquidación
        liquidacion.setDescuentoProntoPago(descuentoProntoPago);
        liquidacion.setDescuentoTrasladoCuenta(descuentoTraslado);
        liquidacion.setValorImpuesto(impuesto);
        liquidacion.setValorTotal(impuesto);

        return liquidacion;
    }

    // Validar que el porcentaje de traslado sea mayor que el de pronto pago
    public boolean validarPorcentajesDescuento() {
        return PORCENTAJE_TRASLADO_CUENTA > PORCENTAJE_PRONTO_PAGO;
    }
}