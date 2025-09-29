public class Linea {
    private String nombre;
    private Marca marca;

    public Linea(String nombre, Marca marca) {
        this.nombre = nombre;
        this.marca = marca;
    }

    @Override
    public String toString() {
        return nombre + " (" + marca.getNombre() + ")";
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Marca getMarca() { return marca; }
    public void setMarca(Marca marca) { this.marca = marca; }
}
