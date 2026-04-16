package vudeojuegos;

import java.util.Date;

public class Reserva {
    private String idReserva;
    private int idCliente;
    private String idVideojuego;
    private Date fechaPrestamo;
    private Date fechaDevolucion;

    public Reserva() {
    }

    public Reserva(String idReserva, int idCliente, String idVideojuego, Date fechaPrestamo, Date fechaDevolucion) {
        this.idReserva = idReserva;
        this.idCliente = idCliente;
        this.idVideojuego = idVideojuego;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    public String getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(String idReserva) {
        this.idReserva = idReserva;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(String idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(Date fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public void crearReserva() {
        System.out.println("Reserva creada con ID: " + idReserva);
    }


}
