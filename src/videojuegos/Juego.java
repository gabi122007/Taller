package vudeojuegos;

public class Juego {
    private String id_videojuego;
    private String titulo;
    private boolean disponibilidad;
    private String genero;
    private String compania;
    private String consola;

    public Juego() {
    }

    public Juego(String id_videojuego, String titulo, boolean disponibilidad, String genero, String compania, String consola) {
        this.id_videojuego = id_videojuego;
        this.titulo = titulo;
        this.disponibilidad = disponibilidad;
        this.genero = genero;
        compania = compania;
        consola = consola;
    }

    public String getId_videojuego() {
        return id_videojuego;
    }

    public void setId_videojuego(String id_videojuego) {
        this.id_videojuego = id_videojuego;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public boolean getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public String getgenero() {
        return genero;
    }

    public void setgenero(String id_genero) {
        this.genero = id_genero;
    }

    public String getcompania() {
        return compania;
    }

    public void setcompania(String id_compañia) {
        compania = id_compañia;
    }

    public String getconsola() {
        return consola;
    }

    public void setconsola(String id_consola) {
        consola = id_consola;
    }

    public void agregarVideojuego() {
        System.out.println("Videojuego agregado: " + titulo);
    }

    public void consultarDisponibilidad() {
        if (disponibilidad) {
            System.out.println("El juego " + titulo + " está disponible.");
        } else {
            System.out.println("El juego " + titulo + " no está disponible.");
        }
    }


}
