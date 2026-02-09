package ArrayDataStructure.SearchingAndSorting;
import java.util.Scanner;
public class BinarySearch {

    public static int binarySearch(int arr[],int n,int target){
        int lb=0;
        int ub=n-1;
        int mid=0;
        while(lb<=ub){
            mid=lb+(ub-lb)/2;
            if(arr[mid]==target){
                return mid;
            }
                if(arr[mid]<target){
                    lb=mid+1;
                }else{
                    ub=mid-1;
                }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array :");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the array element ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target;
        System.out.println("Enter the target element :");
        target=sc.nextInt();

        int ans=binarySearch(arr,n,target);
        System.out.println(ans);

    }
}
