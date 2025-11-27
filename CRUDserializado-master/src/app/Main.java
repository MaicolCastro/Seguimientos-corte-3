package app;

import model.Persona;
import service.PersonaService;

import java.util.Scanner;

public class Main {

    private static final String RUTA = "personas.dat";

    public static void main(String[] args) {

        PersonaService service = new PersonaService(RUTA);
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== CRUD PERSONAS =====");
            System.out.println("1. Crear persona");
            System.out.println("2. Listar personas");
            System.out.println("3. Buscar persona");
            System.out.println("4. Actualizar persona");
            System.out.println("5. Eliminar persona");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");
            while (!sc.hasNextInt()) {
                System.out.println("Ingrese un número válido.");
                sc.next();
            }
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // limpiar buffer

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = sc.nextInt();

                    boolean creado = service.crear(new Persona(id, nombre, edad));
                    if (creado) {
                        System.out.println("✅ Persona creada correctamente.");
                    } else {
                        System.out.println("⚠ No se creó la persona por datos duplicados.");
                    }
                    break;

                case 2:
                    System.out.println("=== LISTA ===");
                    service.listar().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("ID a buscar: ");
                    int idBuscar = sc.nextInt();
                    Persona encontrada = service.buscar(idBuscar);
                    if (encontrada != null) {
                        System.out.println(encontrada);
                    } else {
                        System.out.println("No se encontró persona con ese ID.");
                    }
                    break;

                case 4:
                    System.out.print("ID a actualizar: ");
                    int idActualizar = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();
                    System.out.print("Nueva edad: ");
                    int nuevaEdad = sc.nextInt();

                    service.actualizar(new Persona(idActualizar, nuevoNombre, nuevaEdad));
                    System.out.println("✅ Persona actualizada (no se validan duplicados aquí).");
                    break;

                case 5:
                    System.out.print("ID a eliminar: ");
                    int idEliminar = sc.nextInt();
                    service.eliminar(idEliminar);
                    System.out.println("✅ Persona eliminada (si existía).");
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }
}
