import java.util.*;
public class SelectionSortPractise {
    public static int[] selectionSort(int arr[]){
        int minIndex = 0;
        for(int i=0;i<arr.length-1;i++){
            minIndex = i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[minIndex]>arr[j]){
                    minIndex = j;
                }
            }
             if(i!=minIndex){
                    int temp=arr[minIndex];
                    arr[minIndex]=arr[i];
                    arr[i]=temp;
                }
        }

        return arr;
    }
    public static void main(String[] args) {
        int arr[] = { 9, 3, 6, 1, 2, 8, 4 };
       System.out.println(Arrays.toString(selectionSort(arr)));
    }
}
