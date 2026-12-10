package RutaTec;
import java.util.ArrayList;
public class Datos {
    static final String[] ZONAS = {"Actopan", "El Arenal", "Mineral de la Reforma",
            "Progreso de Obregon", "San Salvador", "Santiago de Anaya"};

    static final ArrayList<Usuario> usuarios = new ArrayList<>();
    static final ArrayList<Viaje> viajes = new ArrayList<>();
    static final ArrayList<Reserva> reservas = new ArrayList<>();

    static Usuario buscarUsuario(String matricula) {
        for (Usuario u : usuarios) if (u.matricula.equalsIgnoreCase(matricula)) return u;
        return null;
    }
    static Viaje buscarViaje(int id) {
        for (Viaje v : viajes) if (v.id == id) return v;
        return null;
    }
    static int siguienteIdViaje() {
        int mayorId = 0;
        for (Viaje viaje : viajes) mayorId = Math.max(mayorId, viaje.id);
        return mayorId + 1;
    }
}