import java.util.*;
public class selectionSort {

    public static void selectionSort(int arr[]){
        for(int i=1;i<arr.length;i++){
            int temp=arr[i];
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
        int arr[]={2,3,5,8,4,7,1};
        selectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
