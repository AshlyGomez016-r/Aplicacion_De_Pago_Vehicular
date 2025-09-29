import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Mensaje de inicio
        System.out.println("Iniciando Sistema de Liquidación de Impuestos Vehiculares...");

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VentanaPrincipal().setVisible(true);
            }
        });
    }
}