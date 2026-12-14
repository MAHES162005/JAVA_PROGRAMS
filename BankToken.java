import java.util.*;

public class BankToken{
    public static void main(String[] args){
        Queue<Integer> queue=new LinkedList<>();

        int token=1;
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("Bank Token Management System");
            System.out.println("1. Generate Token");
            System.out.println("2. Call Next Token");
            System.out.println("3.Waiting Tokens");
            System.out.println("4.Queue Size");
            System.out.println("5.Exit");
            System.out.print("Enter your choice: ");
            int ch=sc.nextInt();
            switch(ch){
                case 1:
                    token++;
                    System.out.println("Token Generated: "+token);
                    queue.offer(token);
                    System.out.println("Token Number:"+queue);
                    break;
                case 2:
                    if(queue.isEmpty()){
                        System.out.println("No Tokens in Queue");
                    }
                    else{
                        System.out.println("Calling Token Number: "+queue.poll());
                    }
                    break;
                case 3:
                    if (queue.isEmpty()){
                        System.out.println("No Tokens in Queue");
                    }
                    else{
                        System.out.println("Waiting Tokens: "+queue);
                    }

                    break;
                case 4:
                    System.out.println("Queue Size: "+queue.size());
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                    break;
            }

        }
    }
}