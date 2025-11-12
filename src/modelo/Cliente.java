
package modelo;

public class Cliente extends Persona{
    private String dni;
    private String correo;
    private String clave;
    private String estado;

    public Cliente() {}

    public Cliente(String dni, String nombre, String apellido, String correo, String clave, String estado) {
        super(nombre, apellido);
        this.dni = dni;
        this.correo = correo;
        this.clave = clave;
        this.estado = estado;
    }

    // Encapsulamiento: getters y setters
    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Implementación del método abstracto de Persona
    @Override
    public String getIdentificacion() {
        return dni;
    }

    // Polimorfismo: sobreescribimos toString para representación clara
    @Override
    public String toString() {
        return "Cliente{" +
                "dni='" + dni + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", correo='" + correo + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
