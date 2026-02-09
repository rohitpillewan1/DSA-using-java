import java.util.*;
public class BinarySearchPractise {
    public static int binarySearch(int arr[],int target,int lb,int ub){
        
        int mid=lb+(ub-lb)/2;
        if (arr[mid]==target){
            return mid;
        }
        if(lb>ub){
            return -1;
        }

        if(arr[mid]<target){
            return binarySearch(arr, target, mid+1, ub);
        }else{
            return binarySearch(arr, target,lb,mid-1);
        }


    }
    public static void main(String[] args) {
        int arr[]={12,15,17,18,21,23,26};
        int ans=binarySearch(arr,25,0,arr.length-1);
        System.out.println(ans);
    }
}
