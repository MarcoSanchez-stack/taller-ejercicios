import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int opcion;

            do {
                System.out.println("\n=== MENU DE EJERCICIOS ===");
                System.out.println("1. Clasificador de triángulos");
                System.out.println("2. Validación de contraseña");
                System.out.println("3. Simulador de cajero");
                System.out.println("4. Pirámide numérica");
                System.out.println("5. Juego de adivinanza");
                System.out.println("0. Salir");
                System.out.print("Elige una opción: ");

                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1 -> ejercicioTriangulo(sc);
                    case 2 -> ejercicioContrasena(sc);
                    case 3 -> ejercicioCajero(sc);
                    case 4 -> ejercicioPiramide(sc);
                    case 5 -> ejercicioAdivinanza(sc);
                    case 0 -> System.out.println("Fin del programa.");
                    default -> System.out.println("Opción inválida.");
                }
            } while (opcion != 0);
        }
    }

    public static void ejercicioTriangulo(Scanner sc) {
        System.out.println("\n--- Clasificador de triángulos ---");
        System.out.print("Ingresa lado 1: ");
        double a = sc.nextDouble();
        System.out.print("Ingresa lado 2: ");
        double b = sc.nextDouble();
        System.out.print("Ingresa lado 3: ");
        double c = sc.nextDouble();

        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Error: esos valores no forman un triángulo.");
            return;
        }

        if (a == b && b == c) {
            System.out.println("Es un triángulo equilátero.");
        } else if (a == b || a == c || b == c) {
            System.out.println("Es un triángulo isósceles.");
        } else {
            System.out.println("Es un triángulo escaleno.");
        }
    }

    public static void ejercicioContrasena(Scanner sc) {
        System.out.println("\n--- Validación de contraseña ---");
        System.out.print("Ingrese la contraseña: ");
        String password = sc.nextLine();

        boolean longitud = password.length() >= 8;
        boolean mayuscula = false;
        boolean numero = false;
        boolean especial = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                mayuscula = true;
            }
            if (Character.isDigit(ch)) {
                numero = true;
            }
            if ("!@#$%&*?".indexOf(ch) != -1) {
                especial = true;
            }
        }

        System.out.println("Longitud: " + (longitud ? "cumple" : "no cumple"));
        System.out.println("Tiene mayúscula: " + (mayuscula ? "cumple" : "no cumple"));
        System.out.println("Tiene número: " + (numero ? "cumple" : "no cumple"));
        System.out.println("Tiene carácter especial: " + (especial ? "cumple" : "no cumple"));

        if (longitud && mayuscula && numero && especial) {
            System.out.println("La contraseña es válida.");
        } else {
            System.out.println("La contraseña no es válida.");
        }
    }

    public static void ejercicioCajero(Scanner sc) {
        System.out.println("\n--- Simulador de cajero ---");
        double saldo = 30000;
        int retiros = 0;
        int opcion;

        do {
            System.out.println("\n1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Consignar dinero");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> System.out.println("Tu saldo actual es: $" + saldo);
                case 2 -> {
                    if (retiros >= 3) {
                        System.out.println("No puedes retirar más. Has alcanzado el límite diario.");
                    } else {
                        System.out.print("Ingrese la cantidad a retirar: ");
                        double monto = sc.nextDouble();

                        if (monto <= 0) {
                            System.out.println("La cantidad debe ser mayor que cero.");
                        } else if (monto > saldo) {
                            System.out.println("No hay suficiente saldo para realizar ese retiro.");
                        } else {
                            saldo -= monto;
                            retiros++;
                            System.out.println("Retiro exitoso. Saldo restante: $" + saldo);
                        }
                    }
                }
                case 3 -> {
                    System.out.print("Ingrese la cantidad a consignar: ");
                    double deposito = sc.nextDouble();

                    if (deposito <= 0) {
                        System.out.println("La cantidad debe ser mayor que cero.");
                    } else {
                        saldo += deposito;
                        System.out.println("Consignación exitosa. Saldo actual: $" + saldo);
                    }
                }
                case 4 -> System.out.println("Saliendo del cajero...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 4);
    }

    public static void ejercicioPiramide(Scanner sc) {
        System.out.println("\n--- Pirámide numérica ---");
        System.out.print("Ingrese la altura de la pirámide: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void ejercicioAdivinanza(Scanner sc) {
        System.out.println("\n--- Juego de adivinanza ---");
        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1;
        int intentos = 0;
        int maxIntentos = 7;
        boolean acerto = false;

        while (intentos < maxIntentos && !acerto) {
            System.out.print("Intento " + (intentos + 1) + "/7: ");
            int intento = sc.nextInt();

            if (intento == numeroSecreto) {
                acerto = true;
                System.out.println("¡Correcto! Adivinaste el número en " + (intentos + 1) + " intentos.");
            } else if (intento > numeroSecreto) {
                System.out.println("Muy alto.");
            } else {
                System.out.println("Muy bajo.");
            }

            intentos++;
        }

        if (!acerto) {
            System.out.println("Se acabaron los intentos. El número era: " + numeroSecreto);
        }
    }
}
