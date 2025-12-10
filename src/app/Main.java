package app;

import model.Reserva;
import service.SistemaReservas;

public class Main {
    public static void main(String[] args) {

        SistemaReservas sistema = new SistemaReservas();

        // crear las reservas
        Reserva r1 = new Reserva(1, "Pepito Pérez", "2025-04-12", 2);
        Reserva r2 = new Reserva(2, "Juanito Alimaña", "2025-03-12", 3);


        sistema.agregarReserva(r1);
        sistema.agregarReserva(r2);


        r1.setDuracionHoras(4);
        System.out.println("\nReserva modificada(Con setter):");
        r1.mostrarInfo();


        System.out.println("\n--- Lista de reservas---");
        sistema.listarReservas();


        System.out.println("\nTotal de reservas: " + sistema.contarReservas());


        try {
            sistema.eliminarReserva(1);
        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }

        // para el manejo de errores
        try {
            sistema.eliminarReserva(10);
        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }


        System.out.println("\n--- Reserva estado final ---");
        sistema.listarReservas();

        // conteo
        System.out.println("\nTotal final de reservas: " + sistema.contarReservas());
    }
}
