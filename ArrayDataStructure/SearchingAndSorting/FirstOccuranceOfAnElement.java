package ArrayDataStructure.SearchingAndSorting;
import java.util.Scanner;
//Time complexity is O(log n)
//space complexity is O(1)
public class FirstOccuranceOfAnElement {
    public static int firstOccurance(int arr[],int target){
        int lb=0;
        int ub=arr.length-1;
        int ans=0;
        int mid=-1;
        while(lb<=ub){
            mid=lb+(ub-lb)/2;
            if(arr[mid]==target){
                ans=mid;
                ub=mid-1;
            }else if(arr[mid]<target){
                lb=mid+1;
            }else{
                ub=mid-1;            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={1,4,4,4,4,5,6,6,6};
        int ans=firstOccurance(arr, 6);
        System.out.println(ans);
    }
}
