package ArrayDataStructure.SearchingAndSorting;
import java.util.*;
// Love Babbar Approach
public class InsertionSort2App {
    public static void insertionSort(int arr[]){
        int temp=0;
       for(int i=1;i<arr.length;i++){
          temp=arr[i];
          int j=i-1;
            for(;j>=0;j--){
                if(arr[j]>temp){
                 arr[j+1]=arr[j];
                }else{
                    break;
                }
            }
            arr[j+1]=temp;
       }
    }
    public static void main(String[] args) {
        int arr[]={7,8,1,2,9,4,5,10,6,3};
        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
