package ArrayDataStructure;
import java.util.*;

public class FindDuplicate {

    public static void main(String[] args) {
        int arr[]={1,2,3,4,4,4,5,5,7,7};
        int arr2[]=new int[100];
        for(int i=0;i<arr2.length;i++){
            arr2[i]=0;
        }

        for(int i=0;i<arr.length;i++){
           arr2[arr[i]]++;
        }

        for(int i=0;i<arr2.length;i++){
            if(arr2[i]>1){
                System.out.println(i);
            }
        }

         ArrayList<Integer> li = new ArrayList<>(10);
         System.out.println(li.size());

        
    }
}
