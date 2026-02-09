import java.util.*;
public class QuickSortPractise {
    public static int partition(int arr[],int l,int r){
        int pivot = arr[l];
        int i=l;
        for(int j=i+1;j<=r;j++){
            if (pivot>arr[j]){
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        int temp = arr[l];
        arr[l] = arr[i];
        arr[i] = temp;

        return i;
    }
    public static void quickSort(int arr[],int l,int r){
        if (l<r){
            int p=partition(arr , l,  r);
            //sort left side of pivot

            quickSort(arr,l,p-1);
            quickSort(arr, p+1, r);
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,9,8,7,6,5,4,3,2,1};
        quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    
}
