import java.util.ArrayList;
import java.util.List;

public class BuscadorVehiculos {
    private List<Vehiculo> listaVehiculos;

    public BuscadorVehiculos(List<Vehiculo> listaVehiculos) {
        this.listaVehiculos = listaVehiculos;
    }

    public List<Vehiculo> buscarPorMarca(String marca) {
        List<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo vehiculo : listaVehiculos) {
            if (vehiculo.getMarca().getNombre().equalsIgnoreCase(marca)) {
                resultado.add(vehiculo);
            }
        }
        return resultado;
    }

    public List<Vehiculo> buscarPorLinea(String linea) {
        List<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo vehiculo : listaVehiculos) {
            if (vehiculo.getLinea().getNombre().equalsIgnoreCase(linea)) {
                resultado.add(vehiculo);
            }
        }
        return resultado;
    }

    public Vehiculo buscarPorAñoMarcaLinea(int año, String marca, String linea) {
        for (Vehiculo vehiculo : listaVehiculos) {
            if (vehiculo.getAño() == año &&
                    vehiculo.getMarca().getNombre().equalsIgnoreCase(marca) &&
                    vehiculo.getLinea().getNombre().equalsIgnoreCase(linea)) {
                return vehiculo;
            }
        }
        return null;
    }

    public List<String> obtenerMarcasDisponibles() {
        List<String> marcas = new ArrayList<>();
        for (Vehiculo vehiculo : listaVehiculos) {
            String marca = vehiculo.getMarca().getNombre();
            if (!marcas.contains(marca)) {
                marcas.add(marca);
            }
        }
        return marcas;
    }

    public List<String> obtenerLineasPorMarca(String marca) {
        List<String> lineas = new ArrayList<>();
        for (Vehiculo vehiculo : listaVehiculos) {
            if (vehiculo.getMarca().getNombre().equalsIgnoreCase(marca)) {
                String linea = vehiculo.getLinea().getNombre();
                if (!lineas.contains(linea)) {
                    lineas.add(linea);
                }
            }
        }
        return lineas;
    }

    public List<Integer> obtenerAñosDisponibles() {
        List<Integer> años = new ArrayList<>();
        for (Vehiculo vehiculo : listaVehiculos) {
            int año = vehiculo.getAño();
            if (!años.contains(año)) {
                años.add(año);
            }
        }
        return años;
    }
}