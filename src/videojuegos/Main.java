package vudeojuegos;

import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definir tamaños
        System.out.print("¿Cuántos clientes desea registrar? ");
        int nClientes = sc.nextInt();
        sc.nextLine();
        Cliente[] clientes = new Cliente[nClientes];

        System.out.print("¿Cuántos juegos desea registrar? ");
        int nJuegos = sc.nextInt();
        sc.nextLine();
        Juego[] juegos = new Juego[nJuegos];

        System.out.print("¿Cuántas reservas desea registrar? ");
        int nReservas = sc.nextInt();
        sc.nextLine();
        Reserva[] reservas = new Reserva[nReservas];

        // Registrar clientes
        for (int i = 0; i < nClientes; i++) {
            Cliente c = new Cliente();
            System.out.println("\n=== Cliente " + (i + 1) + " ===");
            System.out.print("Nombre: ");
            c.setNombre(sc.nextLine());
            System.out.print("Apellido: ");
            c.setApellido(sc.nextLine());
            System.out.println("Identificación:");
            c.setIdentificacion(sc.nextLine());
            c.registrarCliente();
            clientes[i] = c;

        }

        // Registrar juegos
        for (int i = 0; i < nJuegos; i++) {
            Juego j = new Juego();
            System.out.println("\n=== Juego " + (i + 1) + " ===");
            j.setId_videojuego(String.valueOf(i+1));
            System.out.print("Título: ");
            j.setTitulo(sc.nextLine());
            System.out.println("Género:");
            j.setgenero(sc.nextLine());
            System.out.println("Compañía:");
            j.setcompania(sc.nextLine());
            System.out.println("Consola:");
            j.setconsola(sc.nextLine());
            System.out.print("¿Disponible? (true/false): ");
            j.setDisponibilidad(sc.nextBoolean());
            j.agregarVideojuego();
            j.consultarDisponibilidad();
            sc.nextLine();
            juegos[i] = j;
        }

        // Registrar reservas
        for (int i = 0; i < nReservas; i++) {
            Reserva r = new Reserva();
            System.out.println("\n=== Reserva " + (i + 1) + " ===");
            System.out.print("ID de la reserva: ");
            r.setIdReserva(sc.nextLine());
            System.out.print("Número de cliente (índice 0-" + (nClientes - 1) + "): ");
            int idCliente = sc.nextInt()-1;
            sc.nextLine();
            System.out.print("Número de juego (índice 0-" + (nJuegos - 1) + "): ");
            int idJuego = sc.nextInt()-1;
            r.crearReserva();
            sc.nextLine();

            r.setIdCliente(idCliente);
            r.setIdVideojuego(juegos[idJuego].getTitulo()); // guardar título del juego
            r.setFechaPrestamo(new Date());
            r.setFechaDevolucion(new Date(System.currentTimeMillis() + 86400000));
            reservas[i] = r;
        }

        // Mostrar reservas con nombre del cliente y título del juego
        System.out.println("\n=== Lista de Reservas ===");
        for (int i = 0; i < reservas.length; i++) {
            Reserva r = reservas[i];
            Cliente c = clientes[r.getIdCliente()];
            System.out.println("ID Reserva: " + r.getIdReserva() +
                    " | Cliente: " + c.getNombre() + " " + c.getApellido() +
                    " | idjuego: " + r.getIdVideojuego() +
                    " | Juego: " + r.getIdVideojuego() +
                    " | Fecha devolución: " + r.getFechaDevolucion());
        }

        sc.close();
    }
}