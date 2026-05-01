import java.util.Scanner;

class Login<T, U> {
    T username;
    U password;

    Login(T username, U password) {
        this.username = username;
        this.password = password;
    }

    void check(T u, U p) {
        if (username.equals(u) && password.equals(p)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid credentials");
        }
    }
}

public class Generics {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Login<String, String> obj = new Login<>("admin", "1234");

        System.out.print("Enter Username: ");
        String u = sc.nextLine();

        System.out.print("Enter Password: ");
        String p = sc.nextLine();

        obj.check(u, p);
    }
}