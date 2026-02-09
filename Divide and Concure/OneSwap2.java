import java.util.*;
public class OneSwap2 {

    public static void oneSwap2(int arr[],int n){
        int x=-1;
        int y=-1;
        int pivot = arr[0];
        for(int i=1;i<n;i++){
            if(pivot>arr[i]){
                if(x==-1){
                    x=i-1;
                    y=i;
                }else{
                    y=i;
                }
            }
            pivot = arr[i];
        }
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
    public static void main(String[] args) {
        int arr[]={3, 8, 6, 7,5, 9, 10};
        oneSwap2(arr,arr.length);
        System.out.println(Arrays.toString(arr));
    }
}
