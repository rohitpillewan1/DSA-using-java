package ArrayDataStructure;
import java.util.ArrayList;

 
public class DuplicateElementInAnArray {
    public static void main(String[] args) {
        int arr[]={2,4,4,7,10};
        int flag=1;
         for(int i=0;i<arr.length;i++) {
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]==arr[i]){
                    flag=0;
                    System.out.println(arr[i]);
                }
            }
         }
         if(flag==1){
            System.out.println("Duplicate element are not present");
         }
         
    }
}
