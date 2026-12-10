package RutaTec;
public class Operaciones {
    static Usuario registrarUsuario() {
        System.out.println("\n=== REGISTRAR USUARIO ===");
        Usuario.Rol rol = Entrada.elegirRol();
        String nombre = Entrada.leerTexto("Nombre: ");
        String matriculaVehiculo = rol == Usuario.Rol.CONDUCTOR
                ? Entrada.leerTexto("Matricula del vehiculo: ") : "";
        String matricula;
        do {
            matricula = Entrada.leerTexto("Numero de control: ");
            if (Datos.buscarUsuario(matricula) != null) {
                System.out.println("Ese numero de control ya esta registrado.");
                matricula = "";
            }
        } while (matricula.isEmpty());
        Usuario usuario = new Usuario(matricula, nombre, rol, matriculaVehiculo);
        Datos.usuarios.add(usuario);
        System.out.println("Cuenta de " + rol.name().toLowerCase() + " creada para " + nombre + ".");
        return usuario;
    }
    static void publicarViaje(Usuario conductor) {
        if (!esConductor(conductor)) return;
        System.out.println("\n=== PUBLICAR VIAJE ===");
        int zona = Entrada.elegirZona();
        int hora = Entrada.leerEntero("Hora de salida (0-23): ", 0, 23);
        int asientos = Entrada.leerEntero("Asientos disponibles (1-4): ", 1, 4);
        double costo = Entrada.leerPositivo("Precio por pasajero: $");
        Viaje viaje = new Viaje(Datos.siguienteIdViaje(), conductor, zona, hora, asientos, costo);
        Datos.viajes.add(viaje);
        System.out.println("Viaje #" + viaje.id + " publicado.");
    }
    static void buscarYReservar(Usuario pasajero) {
        if (!esPasajero(pasajero)) return;
        System.out.println("\n=== BUSCAR Y RESERVAR ===");
        int zona = Entrada.elegirZona();
        boolean hay = false;
        for (Viaje viaje : Datos.viajes) {
            if (viaje.zona == zona && viaje.hayLugar()) {
                hay = true;
                System.out.printf("  #%d | %d:00 h | %s | lugares %d/%d | $%.2f por pasajero%n",
                        viaje.id, viaje.hora, viaje.conductor.nombre, viaje.ocupados, viaje.asientos,
                        viaje.costoPorPasajero());
                System.out.println("       Calificacion del conductor: " + viaje.conductor.promedioTexto());
            }
        }
        if (!hay) {
            System.out.println("No hay viajes disponibles en esa zona.");
            return;
        }

        Viaje viaje = Datos.buscarViaje(Entrada.leerEntero("Numero de viaje a reservar: ",
                1, Datos.siguienteIdViaje() - 1));
        if (viaje == null || viaje.zona != zona || !viaje.hayLugar()) {
            System.out.println("Viaje no disponible.");
            return;
        }
        if (viaje.conductor == pasajero) {
            System.out.println("No puedes reservar tu propio viaje.");
            return;
        }
        for (Reserva reserva : Datos.reservas) {
            if (reserva.activa && reserva.viaje == viaje && reserva.pasajero == pasajero) {
                System.out.println("Ya tienes una reserva en este viaje.");
                return;
            }
        }
        Datos.reservas.add(new Reserva(viaje, pasajero));
        viaje.ocupados++;
        System.out.printf("Reserva hecha. Lugares ocupados: %d/%d | Tu precio: $%.2f%n",
                viaje.ocupados, viaje.asientos, viaje.costoPorPasajero());
    }
    static void cancelarViaje(Usuario conductor) {
        if (!esConductor(conductor)) return;
        System.out.println("\n=== CANCELAR VIAJE ===");
        boolean hay = listarViajesConductor(conductor, Viaje.Estado.PUBLICADO);
        if (!hay) {
            System.out.println("No tienes viajes publicados que se puedan cancelar.");
            return;
        }
        Viaje viaje = pedirViaje("Numero de viaje a cancelar: ");
        if (viaje == null || viaje.conductor != conductor || viaje.estado != Viaje.Estado.PUBLICADO) {
            System.out.println("No tienes un viaje publicado con ese numero.");
            return;
        }
        viaje.estado = Viaje.Estado.CANCELADO;
        viaje.ocupados = 0;
        for (Reserva reserva : Datos.reservas) {
            if (reserva.viaje == viaje) reserva.activa = false;
        }
        System.out.println("Viaje cancelado. Sus reservas tambien fueron canceladas.");
    }
    static void finalizarViaje(Usuario conductor) {
        if (!esConductor(conductor)) return;
        System.out.println("\n=== FINALIZAR VIAJE ===");
        if (!listarViajesConductor(conductor, Viaje.Estado.PUBLICADO)) {
            System.out.println("No tienes viajes publicados que se puedan finalizar.");
            return;
        }
        Viaje viaje = pedirViaje("Numero de viaje a finalizar: ");
        if (viaje == null || viaje.conductor != conductor || viaje.estado != Viaje.Estado.PUBLICADO) {
            System.out.println("No tienes un viaje publicado con ese numero.");
            return;
        }
        viaje.estado = Viaje.Estado.FINALIZADO;
        System.out.println("Viaje finalizado. Los pasajeros ya pueden calificarlo.");
    }

    static void finalizarParticipacion(Usuario pasajero) {
        if (!esPasajero(pasajero)) return;
        System.out.println("\n=== FINALIZAR MI VIAJE ===");
        if (!listarReservasPasajero(pasajero, true)) {
            System.out.println("No tienes viajes que puedas finalizar.");
            return;
        }
        Viaje viaje = pedirViaje("Numero de viaje a finalizar: ");
        Reserva reserva = buscarReserva(pasajero, viaje);
        if (reserva == null || !reserva.activa || viaje.estado == Viaje.Estado.CANCELADO) {
            System.out.println("No tienes una reserva activa en ese viaje.");
            return;
        }
        if (reserva.finalizada) {
            System.out.println("Tu participacion ya estaba finalizada.");
            return;
        }
        reserva.finalizada = true;
        System.out.println("Tu participacion quedo finalizada. Ya puedes calificar al conductor.");
    }

    static void cancelarReserva(Usuario pasajero) {
        if (!esPasajero(pasajero)) return;
        System.out.println("\n=== CANCELAR RESERVA ===");
        if (!listarReservasPasajero(pasajero, false)) {
            System.out.println("No tienes reservas que se puedan cancelar.");
            return;
        }
        Viaje viaje = pedirViaje("Numero de viaje cuya reserva deseas cancelar: ");
        Reserva reserva = buscarReserva(pasajero, viaje);
        if (reserva == null || !reserva.activa || reserva.finalizada
                || viaje.estado != Viaje.Estado.PUBLICADO) {
            System.out.println("No tienes una reserva cancelable en ese viaje.");
            return;
        }
        reserva.activa = false;
        viaje.ocupados = Math.max(0, viaje.ocupados - 1);
        System.out.println("Reserva cancelada.");
    }

    static void calificarViaje(Usuario pasajero) {
        if (!esPasajero(pasajero)) return;
        System.out.println("\n=== CALIFICAR VIAJE ===");
        Viaje viaje = pedirViaje("Numero de viaje a calificar: ");
        Reserva reserva = buscarReserva(pasajero, viaje);
        if (reserva == null || !reserva.activa || viaje.estado == Viaje.Estado.CANCELADO) {
            System.out.println("No tienes una reserva valida en ese viaje.");
        } else if (viaje.estado != Viaje.Estado.FINALIZADO && !reserva.finalizada) {
            System.out.println("Finaliza tu participacion o espera a que el conductor finalice el viaje.");
        } else if (reserva.calif > 0) {
            System.out.println("Ya calificaste este viaje.");
        } else {
            reserva.calif = Entrada.leerEntero("Calificacion (1-5): ", 1, 5);
            viaje.conductor.sumaCalif += reserva.calif;
            viaje.conductor.numCalif++;
            System.out.println("Gracias por calificar.");
        }
    }

    static void verViajesConductor(Usuario conductor) {
        if (!esConductor(conductor)) return;
        System.out.println("\n=== MIS VIAJES ===");
        if (!listarViajesConductor(conductor, null)) System.out.println("Todavia no has publicado viajes.");
    }

    static void verReservasPasajero(Usuario pasajero) {
        if (!esPasajero(pasajero)) return;
        System.out.println("\n=== MIS RESERVAS ===");
        if (!listarReservasPasajero(pasajero, false)) System.out.println("Todavia no tienes reservas.");
    }

    private static Viaje pedirViaje(String mensaje) {
        if (Datos.viajes.isEmpty()) return null;
        int id = Entrada.leerEntero(mensaje, 1, Datos.siguienteIdViaje() - 1);
        return Datos.buscarViaje(id);
    }

    private static Reserva buscarReserva(Usuario pasajero, Viaje viaje) {
        if (viaje == null) return null;
        Reserva encontrada = null;
        for (Reserva reserva : Datos.reservas) {
            if (reserva.pasajero == pasajero && reserva.viaje == viaje) {
                if (reserva.activa) return reserva;
                encontrada = reserva;
            }
        }
        return encontrada;
    }

    private static boolean listarViajesConductor(Usuario conductor, Viaje.Estado estado) {
        boolean hay = false;
        for (Viaje viaje : Datos.viajes) {
            if (viaje.conductor == conductor && (estado == null || viaje.estado == estado)) {
                hay = true;
                System.out.printf("  #%d | %s | %d:00 h | %s | %d/%d lugares | $%.2f por pasajero%n",
                        viaje.id, Datos.ZONAS[viaje.zona], viaje.hora, viaje.estado,
                        viaje.ocupados, viaje.asientos, viaje.costoPorPasajero());
            }
        }
        return hay;
    }

    private static boolean listarReservasPasajero(Usuario pasajero, boolean soloFinalizables) {
        boolean hay = false;
        for (Reserva reserva : Datos.reservas) {
            if (reserva.pasajero == pasajero && reserva.activa
                    && reserva.viaje.estado != Viaje.Estado.CANCELADO
                    && (!soloFinalizables || !reserva.finalizada)) {
                hay = true;
                System.out.printf("  #%d | %s | conductor %s | %s%n", reserva.viaje.id,
                        Datos.ZONAS[reserva.viaje.zona], reserva.viaje.conductor.nombre,
                        reserva.viaje.estado == Viaje.Estado.FINALIZADO || reserva.finalizada
                                ? "finalizado" : "publicado");
            }
        }
        return hay;
    }

    private static boolean esConductor(Usuario usuario) {
        if (usuario == null || usuario.rol != Usuario.Rol.CONDUCTOR) {
            System.out.println("Esta accion solo esta disponible para conductores.");
            return false;
        }
        return true;
    }

    private static boolean esPasajero(Usuario usuario) {
        if (usuario == null || usuario.rol != Usuario.Rol.PASAJERO) {
            System.out.println("Esta accion solo esta disponible para pasajeros.");
            return false;
        }
        return true;
    }

    static void reporte() {
        System.out.println("\n=== REPORTE GENERAL ===");
        int publicados = 0, finalizados = 0, cancelados = 0, reservasActivas = 0;
        for (Viaje viaje : Datos.viajes) {
            if (viaje.estado == Viaje.Estado.PUBLICADO) publicados++;
            else if (viaje.estado == Viaje.Estado.FINALIZADO) finalizados++;
            else cancelados++;
        }
        for (Reserva reserva : Datos.reservas) if (reserva.activa) reservasActivas++;
        System.out.println("Usuarios: " + Datos.usuarios.size());
        System.out.println("Viajes publicados: " + publicados + " | Finalizados: " + finalizados
                + " | Cancelados: " + cancelados);
        System.out.println("Reservas activas: " + reservasActivas);
        System.out.println("Viajes por zona:");
        for (int zona = 0; zona < Datos.ZONAS.length; zona++) {
            int cantidad = 0;
            for (Viaje viaje : Datos.viajes) if (viaje.zona == zona) cantidad++;
            System.out.println("  " + Datos.ZONAS[zona] + ": " + cantidad);
        }
        System.out.println("Calificacion de conductores:");
        boolean hay = false;
        for (Usuario usuario : Datos.usuarios) {
            if (usuario.rol == Usuario.Rol.CONDUCTOR && usuario.numCalif > 0) {
                hay = true;
                System.out.println("  " + usuario.nombre + ": " + usuario.promedioTexto());
            }
        }
        if (!hay) System.out.println("  Aun no hay calificaciones.");
    }
}

