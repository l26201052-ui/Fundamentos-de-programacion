package RutaTec;
import java.io.*;
public class Archivo {
        static final String ARCHIVO = "rutatec_datos.txt";
        static void guardar() {
            try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
                for (Usuario u : Datos.usuarios)
                    pw.println("U|" + u.matricula + "|" + u.nombre + "|" + u.zona + "|" + u.sumaCalif + "|"
                            + u.numCalif + "|" + u.rol.name() + "|" + u.matriculaVehiculo);
                for (Viaje v : Datos.viajes)
                    pw.println("V|" + v.id + "|" + v.conductor.matricula + "|" + v.zona + "|" + v.hora + "|"
                            + v.asientos + "|" + v.costo + "|" + v.ocupados + "|" + v.estado.name());
                for (Reserva r : Datos.reservas)
                    pw.println("R|" + r.viaje.id + "|" + r.pasajero.matricula + "|" + r.activa + "|" + r.calif
                            + "|" + r.finalizada);
            } catch (IOException e) {
                System.out.println("Aviso: no se pudieron guardar los datos.");
            }
        }

        static boolean eliminarTodos() {
            try (FileWriter archivo = new FileWriter(ARCHIVO)) {
                archivo.write("");
            } catch (IOException e) {
                System.out.println("Aviso: no se pudieron eliminar los datos guardados.");
                return false;
            }
            Datos.usuarios.clear();
            Datos.viajes.clear();
            Datos.reservas.clear();
            return true;
        }
        static void cargar() {
            File f = new File(ARCHIVO);
            if (!f.exists()) return;
            Datos.usuarios.clear();
            Datos.viajes.clear();
            Datos.reservas.clear();
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] p = linea.split("\\|", -1);
                    try {
                        if (p[0].equals("U") && p.length >= 6) {
                            Usuario u = new Usuario(p[1], p[2], Integer.parseInt(p[3]));
                            u.sumaCalif = Integer.parseInt(p[4]);
                            u.numCalif = Integer.parseInt(p[5]);
                            if (p.length >= 8) {
                                u.rol = Usuario.Rol.valueOf(p[6]);
                                u.matriculaVehiculo = p[7];
                            }
                            Datos.usuarios.add(u);
                        } else if (p[0].equals("V") && p.length >= 9) {
                            Usuario conductor = Datos.buscarUsuario(p[2]);
                            if (conductor == null) continue;
                            Viaje v = new Viaje(Integer.parseInt(p[1]), conductor, Integer.parseInt(p[3]),
                                    Integer.parseInt(p[4]), Integer.parseInt(p[5]), Double.parseDouble(p[6]));
                            v.ocupados = Integer.parseInt(p[7]);
                            v.estado = p[8].equalsIgnoreCase("true") ? Viaje.Estado.PUBLICADO
                                    : p[8].equalsIgnoreCase("false") ? Viaje.Estado.FINALIZADO : Viaje.Estado.valueOf(p[8]);
                            Datos.viajes.add(v);
                        } else if (p[0].equals("R") && p.length >= 5) {
                            Viaje viaje = Datos.buscarViaje(Integer.parseInt(p[1]));
                            Usuario pasajero = Datos.buscarUsuario(p[2]);
                            if (viaje == null || pasajero == null) continue;
                            Reserva r = new Reserva(viaje, pasajero);
                            r.activa = Boolean.parseBoolean(p[3]);
                            r.calif = Integer.parseInt(p[4]);
                            if (p.length >= 6) r.finalizada = Boolean.parseBoolean(p[5]);
                            Datos.reservas.add(r);
                        }
                    } catch (RuntimeException e) {
                        System.out.println("Aviso: se omitio un registro invalido del archivo de datos.");
                    }
                }
                for (Usuario u : Datos.usuarios) {
                    if (u.rol == null) {
                        for (Viaje viaje : Datos.viajes) {
                            if (viaje.conductor == u) {
                                u.rol = Usuario.Rol.CONDUCTOR;
                                u.matriculaVehiculo = "Sin dato";
                                break;
                            }
                        }
                        if (u.rol == null) u.rol = Usuario.Rol.PASAJERO;
                    }
                }
                System.out.println("Datos cargados: " + Datos.usuarios.size() + " usuarios, " + Datos.viajes.size() + " viajes.");
            } catch (IOException | RuntimeException e) {
                System.out.println("Aviso: no se pudieron leer todos los datos del archivo.");
            }
        }
    }
