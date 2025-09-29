import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class PanelBusqueda extends JPanel {
    private JComboBox<String> comboMarca;
    private JComboBox<String> comboLinea;
    private JSpinner spinnerAño;
    private JButton botonBuscar;
    private JLabel labelValorComercial;
    private BuscadorVehiculos buscador;

    public PanelBusqueda(BuscadorVehiculos buscador) {
        this.buscador = buscador;
        inicializarComponentes();
        configurarPanel();
    }

    private void inicializarComponentes() {
        // Combo box para marcas
        List<String> marcas = buscador.obtenerMarcasDisponibles();
        comboMarca = new JComboBox<>(marcas.toArray(new String[0]));
        comboMarca.addActionListener(e -> actualizarLineas());

        // Combo box para líneas (inicialmente vacío)
        comboLinea = new JComboBox<>();

        // Spinner para año
        SpinnerNumberModel model = new SpinnerNumberModel(2020, 2015, 2023, 1);
        spinnerAño = new JSpinner(model);

        // Botón de búsqueda
        botonBuscar = new JButton("Buscar Vehículo");

        // Label para mostrar valor comercial
        labelValorComercial = new JLabel("Valor comercial: $0");
        labelValorComercial.setFont(new Font("Arial", Font.BOLD, 14));
        labelValorComercial.setForeground(Color.BLUE);

        // Actualizar líneas iniciales
        actualizarLineas();
    }

    private void configurarPanel() {
        setLayout(new GridLayout(5, 2, 10, 10));
        setBorder(BorderFactory.createTitledBorder("Búsqueda de Vehículo"));

        add(new JLabel("Marca:"));
        add(comboMarca);

        add(new JLabel("Línea:"));
        add(comboLinea);

        add(new JLabel("Año:"));
        add(spinnerAño);

        add(new JLabel(""));
        add(botonBuscar);

        add(new JLabel(""));
        add(labelValorComercial);

        setPreferredSize(new Dimension(400, 200));
    }

    private void actualizarLineas() {
        String marcaSeleccionada = (String) comboMarca.getSelectedItem();
        if (marcaSeleccionada != null) {
            List<String> lineas = buscador.obtenerLineasPorMarca(marcaSeleccionada);
            comboLinea.setModel(new DefaultComboBoxModel<>(lineas.toArray(new String[0])));
        }
    }

    public void setActionListenerBuscar(ActionListener listener) {
        botonBuscar.addActionListener(listener);
    }

    public String getMarcaSeleccionada() {
        return (String) comboMarca.getSelectedItem();
    }

    public String getLineaSeleccionada() {
        return (String) comboLinea.getSelectedItem();
    }

    public int getAñoSeleccionado() {
        return (Integer) spinnerAño.getValue();
    }

    public void setValorComercial(double valor) {
        String valorFormateado = String.format("%,.0f", valor);
        labelValorComercial.setText("Valor comercial: $" + valorFormateado);
    }

    public void limpiarResultado() {
        labelValorComercial.setText("Valor comercial: $0");
    }
}
