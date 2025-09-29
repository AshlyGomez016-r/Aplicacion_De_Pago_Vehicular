import javax.swing.*;
import java.awt.*;

public class PanelLiquidacion extends JPanel {
    private JCheckBox checkProntoPago;
    private JCheckBox checkTrasladoCuenta;
    private JCheckBox checkServicioPublico;
    private JButton botonCalcular;

    public PanelLiquidacion() {
        inicializarComponentes();
        configurarPanel();
    }

    private void inicializarComponentes() {
        checkProntoPago = new JCheckBox("Aplicar descuento por pronto pago (5%)");
        checkTrasladoCuenta = new JCheckBox("Aplicar descuento por traslado de cuenta (8%)");
        checkServicioPublico = new JCheckBox("Aplicar descuento por servicio público ($50,000)");

        botonCalcular = new JButton("Calcular Liquidación");
    }

    private void configurarPanel() {
        setLayout(new GridLayout(4, 1, 10, 10));
        setBorder(BorderFactory.createTitledBorder("Opciones de Liquidación"));

        add(checkProntoPago);
        add(checkTrasladoCuenta);
        add(checkServicioPublico);
        add(botonCalcular);

        setPreferredSize(new Dimension(400, 150));
    }

    public boolean aplicaProntoPago() {
        return checkProntoPago.isSelected();
    }

    public boolean aplicaTrasladoCuenta() {
        return checkTrasladoCuenta.isSelected();
    }

    public boolean aplicaServicioPublico() {
        return checkServicioPublico.isSelected();
    }

    public void setActionListenerCalcular(java.awt.event.ActionListener listener) {
        botonCalcular.addActionListener(listener);
    }

    public void limpiarSelecciones() {
        checkProntoPago.setSelected(false);
        checkTrasladoCuenta.setSelected(false);
        checkServicioPublico.setSelected(false);
    }
}