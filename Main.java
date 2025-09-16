import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EstudianteDAO dao = new EstudianteDAO();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Insertar Estudiante");
            System.out.println("2. Actualizar Estudiante");
            System.out.println("3. Eliminar Estudiante");
            System.out.println("4. Consultar todos los Estudiantes");
            System.out.println("5. Consultar Estudiante por email");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine();
                    System.out.print("Correo: ");
                    String correo = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Estado civil (SOLTERO, CASADO, VIUDO, UNION_LIBRE, DIVORCIADO): ");
                    String estado = sc.nextLine();

                    Estudiante e = new Estudiante(nombre, apellido, correo, edad, estado);
                    dao.insertarEstudiante(e);
                    break;

                case 2:
                    System.out.print("Correo del estudiante a actualizar: ");
                    String correoAct = sc.nextLine();
                    Estudiante estAct = dao.buscarPorCorreo(correoAct);
                    if (estAct != null) {
                        System.out.print("Nuevo nombre: ");
                        estAct.setNombre(sc.nextLine());
                        System.out.print("Nuevo apellido: ");
                        estAct.setApellido(sc.nextLine());
                        System.out.print("Nueva edad: ");
                        estAct.setEdad(sc.nextInt());
                        sc.nextLine();
                        System.out.print("Nuevo estado civil: ");
                        estAct.setEstadoCivil(sc.nextLine());
                        dao.actualizarEstudiante(estAct);
                    } else {
                        System.out.println("⚠️ Estudiante no encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Correo del estudiante a eliminar: ");
                    String correoDel = sc.nextLine();
                    dao.eliminarEstudiante(correoDel);
                    break;

                case 4:
                    List<Estudiante> lista = dao.listarEstudiantes();
                    for (Estudiante est : lista) {
                        System.out.println(est.getId() + " - " + est.getNombre() + " " + est.getApellido() +
                                           " - " + est.getCorreo() + " - " + est.getEdad() +
                                           " - " + est.getEstadoCivil());
                    }
                    break;

                case 5:
                    System.out.print("Correo del estudiante a consultar: ");
                    String correoBus = sc.nextLine();
                    Estudiante estBus = dao.buscarPorCorreo(correoBus);
                    if (estBus != null) {
                        System.out.println(estBus.getId() + " - " + estBus.getNombre() + " " + estBus.getApellido() +
                                           " - " + estBus.getCorreo() + " - " + estBus.getEdad() +
                                           " - " + estBus.getEstadoCivil());
                    } else {
                        System.out.println("⚠️ Estudiante no encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("👋 Saliendo del programa...");
                    break;

                default:
                    System.out.println("⚠️ Opción no válida.");
            }
        } while (opcion != 6);

        sc.close();
    }
}
