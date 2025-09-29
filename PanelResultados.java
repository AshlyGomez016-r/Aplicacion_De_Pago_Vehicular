import javax.swing.*;
import java.awt.*;

public class PanelResultados extends JPanel {
    private JTextArea areaResultados;
    private JLabel labelTotalPagar;

    public PanelResultados() {
        inicializarComponentes();
        configurarPanel();
    }

    private void inicializarComponentes() {
        areaResultados = new JTextArea(10, 30);
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font("Monospaced", Font.PLAIN, 12));

        labelTotalPagar = new JLabel("TOTAL A PAGAR: $0");
        labelTotalPagar.setFont(new Font("Arial", Font.BOLD, 16));
        labelTotalPagar.setForeground(Color.RED);
        labelTotalPagar.setHorizontalAlignment(SwingConstants.CENTER);
    }

    private void configurarPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createTitledBorder("Resultados de Liquidación"));

        add(new JScrollPane(areaResultados), BorderLayout.CENTER);
        add(labelTotalPagar, BorderLayout.SOUTH);

        setPreferredSize(new Dimension(400, 300));
    }

    public void mostrarLiquidacion(Liquidacion liquidacion) {
        StringBuilder sb = new StringBuilder();

        sb.append("=== LIQUIDACIÓN DE IMPUESTO VEHICULAR ===\n\n");
        sb.append("VEHÍCULO:\n");
        sb.append("  Marca: ").append(liquidacion.getVehiculo().getMarca().getNombre()).append("\n");
        sb.append("  Línea: ").append(liquidacion.getVehiculo().getLinea().getNombre()).append("\n");
        sb.append("  Año: ").append(liquidacion.getVehiculo().getAño()).append("\n");
        sb.append("  Placa: ").append(liquidacion.getVehiculo().getPlaca()).append("\n");
        sb.append("  Valor comercial: $").append(String.format("%,.0f", liquidacion.getValorBase())).append("\n\n");

        sb.append("DESCUENTOS APLICADOS:\n");
        if (liquidacion.getDescuentoProntoPago() > 0) {
            sb.append("  Pronto pago (5%): $").append(String.format("%,.0f", liquidacion.getDescuentoProntoPago())).append("\n");
        }
        if (liquidacion.isAplicaServicioPublico()) {
            sb.append("  Servicio público: $50,000\n");
        }
        if (liquidacion.getDescuentoTrasladoCuenta() > 0) {
            sb.append("  Traslado cuenta (8%): $").append(String.format("%,.0f", liquidacion.getDescuentoTrasladoCuenta())).append("\n");
        }

        sb.append("\nRESUMEN:\n");
        sb.append("  Base imponible: $").append(String.format("%,.0f", liquidacion.getValorBase())).append("\n");
        sb.append("  Total descuentos: $").append(String.format("%,.0f", liquidacion.getTotalDescuentos())).append("\n");
        sb.append("  Valor después descuentos: $").append(String.format("%,.0f", liquidacion.getValorBase() - liquidacion.getTotalDescuentos())).append("\n");
        sb.append("  Impuesto (1.5%): $").append(String.format("%,.0f", liquidacion.getValorImpuesto())).append("\n");

        areaResultados.setText(sb.toString());

        String totalPagar = String.format("%,.0f", liquidacion.getValorTotal());
        labelTotalPagar.setText("TOTAL A PAGAR: $" + totalPagar);
    }

    public void limpiarResultados() {
        areaResultados.setText("");
        labelTotalPagar.setText("TOTAL A PAGAR: $0");
    }
}