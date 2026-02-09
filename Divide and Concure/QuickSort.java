import java.util.*;
public class QuickSort {

    public static int partition(int arr[],int l,int h){
        int pivot =arr[l];
        int i=l;
        for(int j=i+1;j<=h;j++){
            if(arr[j]<=pivot){
                i++;
                int temp = arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        int temp = arr[i];
        arr[i]=arr[l];
        arr[l]=temp;

        return i;
    }

    public static void quickSort(int arr[],int l,int h){
        if(l<h){
            int p=partition(arr,l,h);

            //for left partition 
            quickSort(arr,l,p-1);

            //for right partition
            quickSort(arr, p+1, h);
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,9,8,7,6,5,4,3,2,1};
        int n = arr.length;
        System.out.println("Before sorting array element ");
        System.out.println(Arrays.toString(arr));
        quickSort(arr,0,n-1);
         System.out.println(Arrays.toString(arr));
    }
}
