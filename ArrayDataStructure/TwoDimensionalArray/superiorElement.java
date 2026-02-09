import java.util.*;
public class superiorElement {

    public static List< Integer > superiorElements(int []a) {
      
        List<Integer> l1 = new ArrayList<>();
        int temp=a[a.length-1];
       for(int i=a.length-2;i>=0;i--){
           if(a[i]>temp){
            System.out.println(a[i]);
               l1.add(a[i]);
               temp = a[i];
           }
           
       }
     l1.add(a[a.length-1]);
     Collections.sort(l1);
     return l1;
    }
  public static void main(String[] args) {
    int arr[]={1,2,3,2};
    List<Integer> arrList = new ArrayList<Integer>();
    arrList=superiorElements(arr);
    System.out.println(arrList);
  }  
}
