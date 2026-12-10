package RutaTec;

public class Reserva {
    Viaje viaje;
    Usuario pasajero;
    boolean activa = true;
    boolean finalizada;
    int calif;

    Reserva(Viaje viaje, Usuario pasajero) {
        this.viaje = viaje;
        this.pasajero = pasajero;
    }
}

