
package modelo;

public abstract class Persona {
    private String nombre;
    private String apellido;

    public Persona() {}

    public Persona(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    // Encapsulamiento: getters/setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    // Método abstracto para forzar implementación en subclases (abstracción)
    public abstract String getIdentificacion();

    // Polimorfismo: se puede sobreescribir toString en subclases
    @Override
    public String toString() {
        return nombre + " " + apellido;
    }
}
