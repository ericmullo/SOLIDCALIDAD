package srp;

public class UserManager {

    private final UserValidator validator;
    private final UserRepository repository;
    private final NotificationService notificationService;

    public UserManager(UserValidator validator, UserRepository repository, NotificationService notificationService) {
        this.validator = validator;
        this.repository = repository;
        this.notificationService = notificationService;
    }

    public void addUser(String email, String password) {
        if (validator.isValidEmail(email) && validator.isValidPassword(password)) {

            if (repository.existsByEmail(email)) {
                System.out.println("El usuario ya existe.");
            } else {
                repository.save(email, password);
                notificationService.sendWelcomeEmail(email);
            }

        } else {
            System.out.println("Correo o contraseña no validos. Usuario no creado.");
        }
    }

    public void loginUser(String email, String password) {
        if (repository.exists(email, password)) {
            System.out.println("Usuario validado correctamente.");
            System.out.println("Bienvenido: " + email);
        } else {
            System.out.println("El usuario no existe o la contraseña es incorrecta.");
        }
    }
}