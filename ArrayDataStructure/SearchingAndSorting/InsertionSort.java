
package ArrayDataStructure.SearchingAndSorting;
import java.util.*;
/*
  NOTE:-
    1)fully/almost sorted array the insertion sort time complexity is 
     O(n)
    2)unsorted array the insertion sort time complexity is that is worst case
     O(n^2)
    3)Insertion sort is a stable algortihm
 */
public class InsertionSort {

    public static void insertionSort(int arr[]){ 
        for(int i=1;i<arr.length;i++){
            int j=i;
            while(j>0 && arr[j]<arr[j-1]){
                int temp=arr[j];
                arr[j] = arr[j-1];
                arr[j-1]=temp;
                j--;
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={10,4,2,6,8,9,1,3,5};
        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
