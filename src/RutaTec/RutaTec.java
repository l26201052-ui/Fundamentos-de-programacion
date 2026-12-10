package RutaTec;

public class RutaTec {
    public static void main(String[] args) {
        Archivo.cargar();
        System.out.println("   RUTATEC - Viajes compartidos del Tec");
        int opcion;
        do {
            System.out.println("\n----------- MENU PRINCIPAL -----------");
            System.out.println("1. Registrar usuario\n2. Iniciar sesion\n3. Reporte general\n4. Salir");
            opcion = Entrada.leerEntero("Elige una opcion (1-4): ", 1, 4);
            switch (opcion) {
                case 1:
                    Usuario nuevoUsuario = Operaciones.registrarUsuario();
                    Archivo.guardar();
                    mostrarMenuUsuario(nuevoUsuario);
                    break;
                case 2:
                    Usuario usuario = Entrada.pedirUsuario();
                    if (usuario != null) mostrarMenuUsuario(usuario);
                    break;
                case 3:
                    Operaciones.reporte();
                    break;
                default:
                    System.out.println("Gracias por usar RutaTec. Datos guardados.");
            }
        } while (opcion != 4);
        Archivo.guardar();
    }

    private static void mostrarMenuUsuario(Usuario usuario) {
        if (usuario == null) return;
        int opcion;
        do {
            System.out.println("\n=== MENU DE " + usuario.rol.name() + " ===");
            System.out.println("Bienvenido, " + usuario.nombre + ". Numero de control: " + usuario.matricula);
            if (usuario.rol == Usuario.Rol.CONDUCTOR) {
                System.out.println("Vehiculo: " + usuario.matriculaVehiculo);
                System.out.println("1. Publicar viaje\n2. Cancelar viaje\n3. Finalizar viaje\n4. Ver mis viajes\n5. Cerrar sesion");
                opcion = Entrada.leerEntero("Elige una opcion (1-5): ", 1, 5);
                switch (opcion) {
                    case 1: Operaciones.publicarViaje(usuario); break;
                    case 2: Operaciones.cancelarViaje(usuario); break;
                    case 3: Operaciones.finalizarViaje(usuario); break;
                    case 4: Operaciones.verViajesConductor(usuario); break;
                    default: System.out.println("Sesion cerrada.");
                }
            } else {
                System.out.println("1. Buscar y reservar viaje\n2. Finalizar mi viaje\n3. Cancelar reserva");
                System.out.println("4. Calificar viaje\n5. Ver mis reservas\n6. Cerrar sesion");
                opcion = Entrada.leerEntero("Elige una opcion (1-6): ", 1, 6);
                switch (opcion) {
                    case 1: Operaciones.buscarYReservar(usuario); break;
                    case 2: Operaciones.finalizarParticipacion(usuario); break;
                    case 3: Operaciones.cancelarReserva(usuario); break;
                    case 4: Operaciones.calificarViaje(usuario); break;
                    case 5: Operaciones.verReservasPasajero(usuario); break;
                    default: System.out.println("Sesion cerrada.");
                }
            }
            Archivo.guardar();
        } while (usuario.rol == Usuario.Rol.CONDUCTOR ? opcion != 5 : opcion != 6);
    }
}