import java.util.Scanner;

public class App {

    static String nombre = "N/A";
    static double nota1, nota2, nota3;

    public static void main(String[] args) {
        var input = new Scanner(System.in);
        System.out.println(".: BIENVENIDOS :.");
        mostrarMenu(input);
        input.close();
    }

    // Menu
    private static void mostrarMenu(Scanner input) {
        int op;

        do {
            System.out.println("""
                    --- Sistema de Registro de Estudiantes ---

                    1. Registrar datos de un estudiante
                    2. Mostrar datos del estudiante actual
                    3. Calcular promedio de notas del estudiante actual
                    4. Eliminar estudiante
                    0. Salir
                    """);
            System.out.print("Ingresa opcion: ");
            op = input.nextInt();
            input.nextLine(); // limpiar buffer
            System.out.println();

            switch (op) {
                case 1 -> registrarDatos(input);
                case 2 -> mostrarDatos(input);
                case 3 -> {
                    double respuesta = calcularPromedio(input);
                    if (respuesta != -1) {
                        aprovacionNota(respuesta);
                    }
                    System.out.println("Presiona ENTER para continuar:");
                    input.nextLine();
                }
                case 4 -> eliminarDatos(input);

                case 0 -> System.out.println("...Saliendo...");
                default -> System.out.println("Opcion invalida");
            }

        } while (op != 0);
    }

    private static void eliminarDatos(Scanner input) {
        if (nombre.equals("N/A")) {
            System.out.println("No hay registros para eliminar.");
            System.out.println("Presiona ENTER para continuar:");
            input.nextLine();
            return;
        }

        System.out.print("¿Deseas eliminar al estudiante actual? (S/N): ");
        String dele = input.nextLine().trim().toUpperCase();

        if (dele.equals("S")) {
            nombre = "N/A";
            nota1 = nota2 = nota3 = -1;
            System.out.println("...Registro eliminado...");
        } else {
            System.out.println("...Eliminación cancelada...");
        }

        System.out.println("Presiona ENTER para continuar:");
        input.nextLine();
    }

    // Registrar datos del estudiante
    private static void registrarDatos(Scanner input) {
        // Verificar si hay datos previos
        if (!nombre.equals("N/A")) {
            System.out.print("¿Desea sobrescribir los datos anteriores? (S/N): ");
            String resp = input.nextLine().trim().toUpperCase();
            if (!resp.equals("S")) {
                System.out.println("...Registro cancelado...");
                return;
            }
        }

        // Registrar nombre con validación
        String nombreTemp;
        do {
            System.out.print("Ingresa tu nombre: ");
            nombreTemp = input.nextLine();
            if (!validarNombre(nombreTemp)) {
                System.out.println("Nombre inválido. No puede estar vacío.");
            }
        } while (!validarNombre(nombreTemp));
        nombre = nombreTemp;

        // Registrar notas con validación
        nota1 = pedirNota(input, "Nota 1: ");
        nota2 = pedirNota(input, "Nota 2: ");
        nota3 = pedirNota(input, "Nota 3: ");

        System.out.println("Presiona ENTER para continuar:");
        input.nextLine();
        System.out.println("...Registro completado...");
        System.out.println();
    }

    // Validar nombre
    private static boolean validarNombre(String nombre) {
        return nombre != null && !nombre.trim().isEmpty();
    }

    // Validar nota
    private static boolean validarNota(double nota) {
        return nota >= 0 && nota <= 100;
    }

    // Oedir nota
    private static double pedirNota(Scanner input, String mensaje) {
        double nota;
        do {
            System.out.print(mensaje);
            while (!input.hasNextDouble()) {
                System.out.println("Entrada inválida. Debe ser un número.");
                input.next();
            }
            nota = input.nextDouble();
            if (!validarNota(nota)) {
                System.out.println("Nota inválida (" + nota + "). Debe estar entre 0 y 100.");
            }
        } while (!validarNota(nota));
        return nota;
    }

    // Mostrar Datos del estudiante
    private static void mostrarDatos(Scanner input) {
        if (nombre.equals("N/A")) {
            System.out.println("...No hay registros...");
        } else {
            System.out.println("...Mostrando datos del estudiante...");
            System.out.println("Nombre: " + nombre);
            System.out.println("Nota1: " + nota1);
            System.out.println("Nota2: " + nota2);
            System.out.println("Nota3: " + nota3);
        }
        System.out.println("Presiona ENTER para continuar:");
        input.nextLine();
    }

    // Calcula promedio
    private static double calcularPromedio(Scanner input) {
        if (nombre.equals("N/A")) {
            System.out.println("...No hay registros...");
            return -1;
        } else {
            return (nota1 + nota2 + nota3) / 3;
        }
    }

    // Aprobó o reprobó
    private static void aprovacionNota(double promedio) {
        if (promedio >= 60) {
            System.out.printf("El promedio es: %.2f%n", promedio);
            System.out.println("Aprobado :D");
        } else {
            System.out.printf("El promedio es: %.2f%n", promedio);
            System.out.println("Reprobado :(");
        }
    }

}
