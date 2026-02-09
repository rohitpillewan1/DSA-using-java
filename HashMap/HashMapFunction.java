import java.util.*;
public class HashMapFunction{
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();
        // entering data into the HashMap
        map.put(1,"Rohit");
        map.put(2,"Bhagyashri");
        map.put(3,"Aryan");
        map.put(4,"Vaibhav");

        System.out.println("HashMap containing : ="+map);
        System.out.println();

        //get function

        String s= map.get(1);
        System.out.println("at 1 position :"+s);
        System.out.println();

        //containsKey function

        System.out.println(map.containsKey(5));
        System.out.println();

        //entrySet function

        for(Map.Entry<Integer,String> e:map.entrySet()){
            System.out.println(e.getKey() + ":"+e.getValue());
        }
        System.out.println();

        //remove function

        map.remove(4);

        System.out.println(map);
    }
}