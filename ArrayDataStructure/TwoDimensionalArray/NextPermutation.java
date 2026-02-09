import java.util.*;
public class NextPermutation {
    public static void nextPermutation(int arr[]){
        int idx1=0;
        int idx2=0;
        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                idx1 = i;
                break;
            }
        }
        System.out.println(idx1);
        if(idx1<0){
            System.out.println("hello");
           Arrays.sort(arr); 
           return ;
        }else{

            for(int i=arr.length-1;i>=idx1;i--){
            if(arr[i]>arr[idx1]){
                idx2=i;
                break;
            }
       } }
       int temp = arr[idx1];
        arr[idx1]=arr[idx2];
        arr[idx2]=temp;

        Arrays.sort(arr,0+idx1+1,arr.length);
    }
    public static void main(String[] args) {
        int arr[]={1, 2};
        nextPermutation(arr);
        System.out.println(Arrays.toString(arr));
    }
}
