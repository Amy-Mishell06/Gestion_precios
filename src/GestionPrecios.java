import java.util.ArrayList;
import java.util.Scanner;

public class GestionPrecios {

    // ArrayList para almacenar precios
    static ArrayList<Double> precios = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    ingresarPrecio();
                    break;

                case 2:
                    mostrarPrecios();
                    break;

                case 3:
                    precioMasAlto();
                    break;

                case 4:
                    precioMasBajo();
                    break;

                case 5:
                    precioIguales();
                    break;

                case 6:
                    buscarPrecio();
                    break;

                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 7);
    }

    public static void mostrarMenu() {
        System.out.println("===== MENÚ DE PRECIOS INMOBILIARIOS =====");
        System.out.println("1. Ingresar precio");
        System.out.println("2. Mostrar todos los precios");
        System.out.println("3. Mostrar precio más alto");
        System.out.println("4. Mostrar precio más bajo");
        System.out.println("5. Mostrar precios iguales");
        System.out.println("6. Buscar un precio específico");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public static void ingresarPrecio() {
        System.out.print("Ingrese el precio: ");
        double precio = sc.nextDouble();

        if (precio > 0) {
            precios.add(precio);
            System.out.println("Precio agregado correctamente.");
        } else {
            System.out.println("ERROR: El precio debe ser mayor que 0.");
        }
    }

    public static void mostrarPrecios() {
        if (precios.isEmpty()) {
            System.out.println("No existen precios registrados.");
            return;
        }

        System.out.println("Lista de precios:");
        for (double p : precios) {
            System.out.println("$ " + p);
        }
    }

    public static void precioMasAlto() {
        if (precios.isEmpty()) {
            System.out.println("No existen precios registrados.");
            return;
        }

        double max = precios.get(0);
        for (double p : precios) {
            if (p > max) max = p;
        }

        System.out.println("El precio más alto es: $" + max);
    }

    public static void precioMasBajo() {
        if (precios.isEmpty()) {
            System.out.println("No existen precios registrados.");
            return;
        }

        double min = precios.get(0);
        for (double p : precios) {
            if (p < min) min = p;
        }

        System.out.println("El precio más bajo es: $" + min);
    }

    public static void precioIguales() {
        if (precios.isEmpty()) {
            System.out.println("No existen precios registrados.");
            return;
        }

        System.out.print("Ingrese el precio para buscar duplicados: ");
        double precio = sc.nextDouble();

        int contador = 0;
        for (double p : precios) {
            if (p == precio) contador++;
        }

        if (contador > 1) {
            System.out.println("Hay " + contador + " precios iguales a $" + precio);
        } else {
            System.out.println("No hay precios iguales registrados.");
        }
    }

    public static void buscarPrecio() {
        if (precios.isEmpty()) {
            System.out.println("No existen precios registrados.");
            return;
        }

        System.out.print("Ingrese el precio a buscar: ");
        double precio = sc.nextDouble();

        if (precios.contains(precio)) {
            System.out.println("El precio $" + precio + " SÍ se encuentra registrado.");
        } else {
            System.out.println("El precio $" + precio + " NO está registrado.");
        }
    }
}
