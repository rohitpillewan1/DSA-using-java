import java.util.*;
// Q1. Given an array where all its elements are sorted in increasing order except two swapped 
// elements, sort it in linear time. Assume there are no duplicates in the array.

//  arr[] = [3, 8, 6, 7, 5, 9, 10]  

//  arr[] = [3, 5, 6, 7, 8, 9, 10]
public class OneSwap {

    public static void oneSwap(int arr[]){
        int in=0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]<arr[i+1]){
                continue;
            }else{
                in=i;
                break;
            }
        }
        int pivot=arr[in];
        int i=in;
        for(int j=i+1;j<arr.length;j++){
            if(pivot>arr[j]){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i];
        arr[i] = arr[in];
        arr[in] = temp;
    }
    public static void main(String[] args) {
       int arr[] = {3,8,6,7,5,9,10};
       oneSwap(arr);
       System.out.println(Arrays.toString(arr));

    }
}
