package ArrayDataStructure.SearchingAndSorting;
import java.util.Scanner;
public class LinearSearch {
    //time complexity is O(n)
    //space complexity is O(1)

    public static boolean linearSearch(int arr[],int t){
        boolean b=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==t){
                b= true;
            }
        }
        return b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter the size of array :");
        n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the array element :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int target_number;
        System.out.println("Enter the target number :");
        target_number=sc.nextInt();
        boolean b=linearSearch(arr,target_number);
        if(b)
            System.out.println("Element is present");
        else
            System.out.println("Element is not present");

    }
}
