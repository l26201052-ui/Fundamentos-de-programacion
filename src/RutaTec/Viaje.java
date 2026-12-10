package RutaTec;

public class Viaje {
    enum Estado { PUBLICADO, FINALIZADO, CANCELADO }
    int id, zona, hora, asientos, ocupados;
    Usuario conductor;
    double costo;
    Estado estado = Estado.PUBLICADO;
    Viaje(int id, Usuario conductor, int zona, int hora, int asientos, double costo) {
        this.id = id;
        this.conductor = conductor;
        this.zona = zona;
        this.hora = hora;
        this.asientos = asientos;
        this.costo = costo;
    }
    boolean hayLugar() {
        return estado == Estado.PUBLICADO && ocupados < asientos;
    }
    double costoPorPasajero() {
        return costo;
    }
}

