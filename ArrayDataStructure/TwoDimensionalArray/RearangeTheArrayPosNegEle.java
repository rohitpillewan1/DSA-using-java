import java.util.*;
public class RearangeTheArrayPosNegEle {

    public static int[] reArrange(int arr[],int l,int r){
      int i=0,j=1;
      int arr2[] = new int[arr.length];
      for(int k=0;k<arr.length;k++){
        if(arr[k]<0){
            arr2[j]=arr[k];
            j+=2;
        }else{
            arr2[i]=arr[k];
            i+=2;
        }
      }

      return arr2;
    
    }
    public static void main(String[] args) {
        int arr[] = {3,1,-2,-5,2,-4};
       int ans[] =  reArrange(arr,0,arr.length-1);
        System.out.println(Arrays.toString(ans));
    }
}
