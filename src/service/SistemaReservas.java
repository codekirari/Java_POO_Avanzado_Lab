package service;

import model.Reserva;
import java.util.ArrayList;

public class SistemaReservas {

    private ArrayList<Reserva> reservas = new ArrayList<>();

    public void agregarReserva(Reserva r) {
        reservas.add(r);
        System.out.println("Reserva agregada correctamente.☑️");
    }

    public void eliminarReserva(int idReserva) throws Exception {
        boolean encontrada = false;

        for (Reserva r : reservas) {
            if (r.getIdReserva() == idReserva) {
                reservas.remove(r);
                encontrada = true;
                System.out.println("Reserva eliminada correctamente.");
                break;
            }
        }

        if (!encontrada) {
            throw new Exception("No existe una reserva con el ID: " + idReserva);
        }
    }


    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }

        for (Reserva r : reservas) {
            System.out.println("ID: " + r.getIdReserva() +
                    " - Cliente: " + r.getCliente() +
                    " - Fecha: " + r.getFecha() +
                    " - Horas: " + r.getDuracionHoras());
        }
    }

    public int contarReservas() {
        return reservas.size();
    }
}
