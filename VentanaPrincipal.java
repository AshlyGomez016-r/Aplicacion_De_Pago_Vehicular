import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {
    private BaseDatosVehiculos baseDatos;
    private BuscadorVehiculos buscador;
    private CalculadoraImpuestos calculadora;
    private PanelBusqueda panelBusqueda;
    private PanelLiquidacion panelLiquidacion;
    private PanelResultados panelResultados;
    private Vehiculo vehiculoSeleccionado;

    public VentanaPrincipal() {
        this.baseDatos = new BaseDatosVehiculos();
        this.buscador = new BuscadorVehiculos(baseDatos.getVehiculos());
        this.calculadora = new CalculadoraImpuestos();

        inicializarComponentes();
        configurarVentana();
        conectarEventos();
    }

    private void inicializarComponentes() {
        panelBusqueda = new PanelBusqueda(buscador);
        panelLiquidacion = new PanelLiquidacion();
        panelResultados = new PanelResultados();

        // Organizar paneles
        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new BoxLayout(panelIzquierdo, BoxLayout.Y_AXIS));
        panelIzquierdo.add(panelBusqueda);
        panelIzquierdo.add(panelLiquidacion);

        setLayout(new BorderLayout(10, 10));
        add(panelIzquierdo, BorderLayout.WEST);
        add(panelResultados, BorderLayout.CENTER);

        // Validar porcentajes de descuento
        if (!calculadora.validarPorcentajesDescuento()) {
            JOptionPane.showMessageDialog(this,
                    "Error: El porcentaje de traslado debe ser mayor que el de pronto pago",
                    "Error de Configuración",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void configurarVentana() {
        setTitle("Sistema de Liquidación de Impuestos Vehiculares");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(true);
    }

    private void conectarEventos() {
        // Evento para buscar vehículo
        panelBusqueda.setActionListenerBuscar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarVehiculo();
            }
        });

        // Evento para calcular liquidación
        panelLiquidacion.setActionListenerCalcular(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularLiquidacion();
            }
        });
    }

    private void buscarVehiculo() {
        try {
            String marca = panelBusqueda.getMarcaSeleccionada();
            String linea = panelBusqueda.getLineaSeleccionada();
            int año = panelBusqueda.getAñoSeleccionado();

            if (marca == null || linea == null) {
                JOptionPane.showMessageDialog(this,
                        "Seleccione marca y línea del vehículo",
                        "Error",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            vehiculoSeleccionado = buscador.buscarPorAñoMarcaLinea(año, marca, linea);

            if (vehiculoSeleccionado != null) {
                panelBusqueda.setValorComercial(vehiculoSeleccionado.getValorComercial());
                panelResultados.limpiarResultados();
                panelLiquidacion.limpiarSelecciones();
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se encontró ningún vehículo con los criterios especificados",
                        "Vehículo No Encontrado",
                        JOptionPane.INFORMATION_MESSAGE);
                panelBusqueda.limpiarResultado();
                vehiculoSeleccionado = null;
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al buscar vehículo: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void calcularLiquidacion() {
        if (vehiculoSeleccionado == null) {
            JOptionPane.showMessageDialog(this,
                    "Primero debe buscar y seleccionar un vehículo",
                    "Vehículo No Seleccionado",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            boolean aplicaProntoPago = panelLiquidacion.aplicaProntoPago();
            boolean aplicaTrasladoCuenta = panelLiquidacion.aplicaTrasladoCuenta();
            boolean aplicaServicioPublico = panelLiquidacion.aplicaServicioPublico();

            Liquidacion liquidacion = calculadora.calcularLiquidacion(
                    vehiculoSeleccionado,
                    aplicaProntoPago,
                    aplicaTrasladoCuenta,
                    aplicaServicioPublico
            );

            panelResultados.mostrarLiquidacion(liquidacion);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al calcular liquidación: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Establecer look and feel del sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VentanaPrincipal().setVisible(true);
            }
        });
    }
}
