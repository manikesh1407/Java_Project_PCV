//public class MainApp {
    import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        UserAccount user = new UserAccount(username, password);
        SecurityValidator validator = new SecurityValidator();

        if (validator.isValid(user)) {
            System.out.println("Password is VALID");
        } else {
            System.out.println("Password is INVALID");
        }

        sc.close();
    }
}
    
//}
