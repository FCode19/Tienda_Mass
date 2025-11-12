
package modelo;

public abstract class Item {
    private String nombre;
    private String marca;

    public Item() {}

    public Item(String nombre, String marca) {
        this.nombre = nombre;
        this.marca = marca;
    }

    // Encapsulamiento: getters/setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    // Método abstracto para forzar implementación en subclases (abstracción)
    public abstract String getIdentificador();

    @Override
    public String toString() {
        return nombre + " (" + marca + ")";
    }
}
