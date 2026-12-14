import java.util.ArrayList;
import java.util.*;
public class Lower_bound {
    public static void addnum(List<? super Integer>list){
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list);
    }

    public static void main(String[] args){
        List<Number> list1=new ArrayList<>();
        addnum(list1);
        List<Object> list2=new ArrayList<>();
        addnum(list2);
    }
    
}
