import java.util.*;
public class TypesOfHashMap {
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();
        //its maintain the order
        map.put(3,"Rohit");
        map.put(2,"Vaibhav");
        map.put(1,"aryan");
        map.put(4,"sagar");
        System.out.println("map : "+map);

        LinkedHashMap<Integer,String>map1 = new LinkedHashMap<>();
        map1.put(3,"Rohit");
        map1.put(2,"Vaibhav");
        map1.put(1,"aryan");
        map1.put(4,"sagar");
        System.out.println("map1 : "+map1);

        TreeMap<Integer,String>map2 = new TreeMap<>();
        map2.put(3,"Rohit");
        map2.put(2,"Vaibhav");
        map2.put(1,"aryan");
        map2.put(4,"sagar");
        System.out.println("map2 : "+map2);

        
        

    }
}
