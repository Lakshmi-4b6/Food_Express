import java.util.Scanner;

import com.tap.daoimpl.UserDaoImpl;
import com.tap.model.User;

public class Launch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the userName");
        String name = scanner.next();

        System.out.println("Enter the userEmail");
        String email = scanner.next();

        System.out.println("Enter the userPhNo");
        String phno = scanner.next();

        System.out.println("Enter the userAddress");
        String addr = scanner.next();

        System.out.println("Enter the userPassword");
        String password = scanner.next();

        System.out.println("Enter the userRole");
        String role = scanner.next();

        // userId is NOT included because it is auto-increment
        User user = new User(name, email, password, phno, addr, role);

        UserDaoImpl userdao = new UserDaoImpl();
        userdao.addUser(user);

        System.out.println("User added successfully!");
    }
}
