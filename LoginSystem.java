import java.util.HashMap;
import java.util.Scanner;
public class LoginSystem {
    public static void main(String[] args) {
        HashMap<String, String> users = new HashMap<>();
        users.put("varshitha", "1234");  // updated username
        users.put("admin", "admin123");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();
        if (users.containsKey(username)) {
            if (users.get(username).equals(password)) {
                System.out.println("Login Successful ✅");
            } else {
                System.out.println("Incorrect Password ❌");
            }
        } else {
            System.out.println("Username not found ❌");
        }
    }
}
