package vudeojuegos;

public class Cliente {
    private String idCliente;
    private String nombre;
    private String apellido;
    private String Identificacion;

    public Cliente() {
    }

    public Cliente(String idCliente, String nombre, String apellido, String Identificacion) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.Identificacion = Identificacion;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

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

    public String getIdentificacion() {
        return Identificacion;
    }

    public void setIdentificacion(String idIdentificacion) {
        this.Identificacion = idIdentificacion;
    }

    public void registrarCliente() {
        System.out.println("Cliente registrado: " + nombre + " " + apellido);
    }


}
