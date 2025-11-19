
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter username: ");
        String username = sc.nextLine();

        System.out.println("Enter role: ");
        String role = sc.nextLine();

        User user = new User (username, role);

        SecurityLayer security = new SecurityLayer();

        System.out.println("Enter password: ");
        String password= sc.nextLine();

        if(!security.passwordCheck(password)){
            System.out.println("Incorrect password. Access Denied");
            return;
        }

        if (!security.twoFactorCheck()) {
            System.out.println("2FA failed. Access Denied");
            return;
        }

        if (!security.intrusionDetection(user)) {
            System.out.println("Intrusion blocked.");
            return;
        }

        System.out.println("Security check passed!");
        System.out.println("Welcome, "+ getUsername());


        permissionManager pm = new permissionManager();

        pm.getPermission(user);

    }


    
}
