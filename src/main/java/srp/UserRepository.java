package srp;

import java.util.ArrayList;

public class UserRepository {

    private ArrayList<String> emails = new ArrayList<>();
    private ArrayList<String> passwords = new ArrayList<>();

    public void save(String email, String password) {
        emails.add(email);
        passwords.add(password);

        System.out.println("Usuario guardado correctamente.");
        System.out.println("Email: " + email);
    }

    public boolean exists(String email, String password) {
        for (int i = 0; i < emails.size(); i++) {
            if (emails.get(i).equals(email) && passwords.get(i).equals(password)) {
                return true;
            }
        }
        return false;
    }

    public boolean existsByEmail(String email) {
        for (String savedEmail : emails) {
            if (savedEmail.equals(email)) {
                return true;
            }
        }
        return false;
    }
}