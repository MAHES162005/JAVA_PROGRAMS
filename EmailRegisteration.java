
import java.util.*;

public class EmailRegisteration {
    public static void main(String[] args) {

        Set<String> emails = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== EMAIL REGISTRATION =====");
            System.out.println("1. Register Email");
            System.out.println("2. Display Emails");
            System.out.println("3. Search Email");
            System.out.println("4. Delete Email");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Email: ");
                    String email = sc.next();

                    if (emails.add(email)) {
                        System.out.println("Email Registered Successfully!");
                    } else {
                        System.out.println("Email Already Exists!");
                    }
                    break;

                case 2:
                    System.out.println("Registered Emails: " + emails);
                    break;

                case 3:
                    System.out.print("Enter Email to Search: ");
                    email = sc.next();

                    if (emails.contains(email)) {
                        System.out.println("Email Found!");
                    } else {
                        System.out.println("Email Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Email to Delete: ");
                    email = sc.next();

                    if (emails.remove(email)) {
                        System.out.println("Email Deleted Successfully!");
                    } else {
                        System.out.println("Email Not Found!");
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
