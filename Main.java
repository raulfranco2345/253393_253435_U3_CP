import java.util.Scanner;

/**
 * Caso Práctico #5 - Línea de autobuses.
 * Menú del operador para administrar pasajeros con un árbol binario.
 */
public class Main {

    private static final int OPCION_AGREGAR = 1;
    private static final int OPCION_LISTA_COMPLETA = 2;
    private static final int OPCION_ADULTOS_MAYORES = 3;
    private static final int OPCION_SALIR = 4;

    private static final int EDAD_MAXIMA = 120;

    private static final Scanner ENTRADA = new Scanner(System.in);
    private static final ArbolBinario ARBOL = new ArbolBinario();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            procesarOpcion(opcion);
        } while (opcion != OPCION_SALIR);
        ENTRADA.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== LINEA DE AUTOBUSES =====");
        System.out.println(OPCION_AGREGAR + ". Agregar pasajero");
        System.out.println(OPCION_LISTA_COMPLETA + ". Ver lista completa de pasajeros");
        System.out.println(OPCION_ADULTOS_MAYORES + ". Ver pasajeros adultos mayores");
        System.out.println(OPCION_SALIR + ". Salir");
    }

    private static void procesarOpcion(int opcion) {
        switch (opcion) {
            case OPCION_AGREGAR:
                agregarPasajero();
                break;
            case OPCION_LISTA_COMPLETA:
                verListaCompleta();
                break;
            case OPCION_ADULTOS_MAYORES:
                verAdultosMayores();
                break;
            case OPCION_SALIR:
                System.out.println("Saliendo del programa...");
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }

    private static void agregarPasajero() {
        String nombre = leerNombre();
        int edad = leerEdad();
        int numeroAsiento = leerAsientoDisponible();

        ARBOL.insertar(new Pasajero(nombre, edad, numeroAsiento));
        System.out.println("Pasajero registrado correctamente.");
    }

    private static void verListaCompleta() {
        if (ARBOL.estaVacio()) {
            System.out.println("No hay pasajeros registrados.");
            return;
        }
        ARBOL.mostrarPasajeros();
    }

    private static void verAdultosMayores() {
        if (ARBOL.estaVacio()) {
            System.out.println("No hay pasajeros registrados.");
            return;
        }
        int total = ARBOL.mostrarAdultosMayores();
        if (total == 0) {
            System.out.println("No hay pasajeros adultos mayores.");
        } else {
            System.out.println("Total de adultos mayores: " + total);
        }
    }

    private static String leerNombre() {
        System.out.print("Nombre del pasajero: ");
        String nombre = ENTRADA.nextLine().trim();
        while (nombre.isEmpty()) {
            System.out.print("El nombre no puede estar vacio. Intente de nuevo: ");
            nombre = ENTRADA.nextLine().trim();
        }
        return nombre;
    }

    private static int leerEdad() {
        int edad = leerEntero("Edad: ");
        while (edad <= 0 || edad > EDAD_MAXIMA) {
            edad = leerEntero("Edad no valida. Intente de nuevo: ");
        }
        return edad;
    }

    private static int leerAsientoDisponible() {
        int numeroAsiento = leerEntero("Numero de asiento: ");
        while (numeroAsiento <= 0 || ARBOL.existeAsiento(numeroAsiento)) {
            if (numeroAsiento <= 0) {
                numeroAsiento = leerEntero("Numero no valido. Intente de nuevo: ");
            } else {
                numeroAsiento = leerEntero("El asiento " + numeroAsiento
                        + " ya esta ocupado. Ingrese otro: ");
            }
        }
        return numeroAsiento;
    }

    /**
     * Lee un número entero, repitiendo la solicitud si la entrada no es válida.
     */
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = ENTRADA.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }
}
