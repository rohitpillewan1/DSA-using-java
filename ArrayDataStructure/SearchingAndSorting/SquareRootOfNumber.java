package ArrayDataStructure.SearchingAndSorting;
import java.util.Scanner;
public class SquareRootOfNumber {

    public static int squareRoot(int n){
        int lb=0;
        int ub=n-1;
        int mid=0;
        int ans=0;
        while(lb<=ub){
            mid=lb+(ub-lb)/2;
            if((mid*mid)<=n){
                ans=mid;
                lb=mid+1;
            }else{
                ub=mid-1;
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number for finding the square root :");
        int  n=sc.nextInt();
        int ans=squareRoot(n);
        System.out.println("Square root of the given number is :"+ans);
    }
}
