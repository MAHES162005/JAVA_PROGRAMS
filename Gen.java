//import java.util.*;

public class Gen{
    public static <H> void printArray(H [] array){
        for(H item : array){
            System.out.print(item);
        }
    }
    public static void main(String[] args){
        String[] names={"Mahes","Selva"};
        Integer[] nums={20,19};
        Double[] doub={20.5,40.5};
        
        System.out.println("Student Names :/n");
        printArray(names);
        System.out.println("Student Ages :/n");
        printArray(nums);
        System.out.println("Marks =");
        printArray(doub);
    }
}