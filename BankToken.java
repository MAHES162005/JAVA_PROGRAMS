import java.util.*;

public class BankToken {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        int token = 0;

        while (true) {
            System.out.println("\n===== BANK TOKEN MANAGEMENT =====");
            System.out.println("1. Generate Token");
            System.out.println("2. Call Next Token");
            System.out.println("3. Display Waiting Tokens");
            System.out.println("4. Queue Size");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    token++;
                    queue.offer(token);
                    System.out.println("Token Generated: " + token);
                    break;

                case 2:
                    if (queue.isEmpty()) {
                        System.out.println("No Tokens in Queue!");
                    } else {
                        System.out.println("Calling Token: " + queue.poll());
                    }
                    break;

                case 3:
                    if (queue.isEmpty()) {
                        System.out.println("No Tokens in Queue!");
                    } else {
                        System.out.println("Waiting Tokens: " + queue);
                    }
                    break;

                case 4:
                    System.out.println("Queue Size: " + queue.size());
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