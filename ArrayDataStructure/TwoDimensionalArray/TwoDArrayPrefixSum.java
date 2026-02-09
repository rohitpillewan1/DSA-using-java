//Time complexity is O(m*n)
//Space coplexity is O(1)
//BruteForce Approach
import java.util.*;
import java.util.Scanner;
public class TwoDArrayPrefixSum {
    public static int prefixSum(int[][] arr,int r1,int c1,int r2,int c2){
        int sum = 0;
        for(int i=r1;i<=r2;i++){
            for(int j=c1;j<=c2;j++){
                sum += arr[i][j];
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][]={
            {1,1,1,1},
            {1,1,1,1},
            {1,1,1,1},
            {1,1,1,1}
        };
        int r1,r2,c1,c2;
        System.out.println("Enter  the 1st row and col position");
        r1=sc.nextInt();
        c1=sc.nextInt();
        System.out.println("Enter the 2nd row and col position");
        r2=sc.nextInt();
        c2=sc.nextInt();
        int ans=prefixSum(arr,r1,c1,r2,c2);
        System.out.println("Sum ="+ans);
    }
}
