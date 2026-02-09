package ArrayDataStructure.SearchingAndSorting;
import java.util.*;
public class samp {

    public static void insertionSort(int arr[]){
       for(int i=1;i<arr.length;i++){
            int j=i;
                while(j>0 && arr[j]<arr[j-1]){
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                    j--;
                }
       }

    }
    public static void main(String[] args) {
        int arr[]={4,2,3,5,1};
        //         0 1 2 3 4
        //         2 4 3 5 1
        //         2 3 4 5 1
        //         2 3 4 1 5
        //         2 3 1 4 5
        //         2 1 3 4 5
        //         1 2 3 4 5
        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
