import java.util.ArrayList;
import java.util.List;

public class BaseDatosVehiculos {
    private List<Vehiculo> vehiculos;

    public BaseDatosVehiculos() {
        this.vehiculos = new ArrayList<>();
        inicializarDatos();
    }

    private void inicializarDatos() {
        // Crear marcas
        Marca toyota = new Marca("Toyota", "TOY");
        Marca ford = new Marca("Ford", "FOR");
        Marca chevrolet = new Marca("Chevrolet", "CHE");
        Marca nissan = new Marca("Nissan", "NIS");
        Marca kia = new Marca("Kia", "KIA");

        // Crear líneas para Toyota
        Linea corolla = new Linea("Corolla", toyota);
        Linea camry = new Linea("Camry", toyota);
        Linea rav4 = new Linea("RAV4", toyota);

        // Crear líneas para Ford
        Linea focus = new Linea("Focus", ford);
        Linea explorer = new Linea("Explorer", ford);
        Linea mustang = new Linea("Mustang", ford);

        // Crear líneas para Chevrolet
        Linea spark = new Linea("Spark", chevrolet);
        Linea cruze = new Linea("Cruze", chevrolet);
        Linea tracker = new Linea("Tracker", chevrolet);

        // Crear líneas para Nissan
        Linea versa = new Linea("Versa", nissan);
        Linea sentra = new Linea("Sentra", nissan);
        Linea xtrail = new Linea("X-Trail", nissan);

        // Crear líneas para Kia
        Linea rio = new Linea("Rio", kia);
        Linea sportage = new Linea("Sportage", kia);
        Linea sorento = new Linea("Sorento", kia);

        // Agregar vehículos a la base de datos
        vehiculos.add(new Vehiculo("ABC123", toyota, corolla, 2020, 45000000, false));
        vehiculos.add(new Vehiculo("DEF456", toyota, camry, 2021, 65000000, false));
        vehiculos.add(new Vehiculo("GHI789", toyota, rav4, 2022, 85000000, false));

        vehiculos.add(new Vehiculo("JKL012", ford, focus, 2019, 35000000, false));
        vehiculos.add(new Vehiculo("MNO345", ford, explorer, 2020, 75000000, true));
        vehiculos.add(new Vehiculo("PQR678", ford, mustang, 2021, 120000000, false));

        vehiculos.add(new Vehiculo("STU901", chevrolet, spark, 2018, 25000000, true));
        vehiculos.add(new Vehiculo("VWX234", chevrolet, cruze, 2020, 40000000, false));
        vehiculos.add(new Vehiculo("YZA567", chevrolet, tracker, 2022, 60000000, false));

        vehiculos.add(new Vehiculo("BCD890", nissan, versa, 2019, 30000000, true));
        vehiculos.add(new Vehiculo("EFG123", nissan, sentra, 2021, 45000000, false));
        vehiculos.add(new Vehiculo("HIJ456", nissan, xtrail, 2022, 70000000, false));

        vehiculos.add(new Vehiculo("KLM789", kia, rio, 2020, 32000000, false));
        vehiculos.add(new Vehiculo("NOP012", kia, sportage, 2021, 55000000, false));
        vehiculos.add(new Vehiculo("QRS345", kia, sorento, 2022, 68000000, true));
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public void agregarVehiculo(Vehiculo vehiculo) {
        vehiculos.add(vehiculo);
    }
}