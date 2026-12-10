package RutaTec;

public class Usuario {
    enum Rol { CONDUCTOR, PASAJERO }
    String matricula, nombre, matriculaVehiculo;
    int zona, sumaCalif, numCalif;
    Rol rol;
    Usuario(String matricula, String nombre, int zona) {
        this(matricula, nombre, zona, null, "");
    }
    Usuario(String matricula, String nombre, Rol rol, String matriculaVehiculo) {
        this(matricula, nombre, -1, rol, matriculaVehiculo);
    }
    private Usuario(String matricula, String nombre, int zona, Rol rol, String matriculaVehiculo) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.zona = zona;
        this.rol = rol;
        this.matriculaVehiculo = matriculaVehiculo;
    }
    String promedioTexto() {
        return numCalif == 0 ? "sin calificaciones"
                : String.format("%.1f / 5 (%d calif.)", (double) sumaCalif / numCalif, numCalif);
    }
}