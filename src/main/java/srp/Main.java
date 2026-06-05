package srp;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        UserValidator validator = new UserValidator();
        UserRepository repository = new UserRepository();
        NotificationService notificationService = new NotificationService();

        UserManager userManager = new UserManager(
                validator,
                repository,
                notificationService
        );

        int opcion;

        do {
            System.out.println("\n===== MENU DE USUARIOS =====");
            System.out.println("1. Crear usuario");
            System.out.println("2. Validar usuario");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese correo: ");
                    String emailCrear = scanner.nextLine();

                    System.out.print("Ingrese contraseña: ");
                    String passwordCrear = scanner.nextLine();

                    userManager.addUser(emailCrear, passwordCrear);
                    break;

                case 2:
                    System.out.print("Ingrese correo: ");
                    String emailValidar = scanner.nextLine();

                    System.out.print("Ingrese contraseña: ");
                    String passwordValidar = scanner.nextLine();

                    userManager.loginUser(emailValidar, passwordValidar);
                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (opcion != 3);

        scanner.close();
    }
}